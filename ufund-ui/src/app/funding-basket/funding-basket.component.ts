import { Component, OnInit } from '@angular/core';
import { Need } from '../need';
import { BasketService } from '../basket.service';
import { NeedService } from '../need.service';

@Component({
  selector: 'app-basket',
  templateUrl: './funding-basket.component.html',
  styleUrls: ['./funding-basket.component.css'],
})
export class FundingBasketComponent implements OnInit {
  basket: Need[] = [];
  selectedNeed: Need | null = null; // Track the selected need for modal
  quantityToSet: number = 1; // Track quantity to add
  editErrorMessage: string = ''; // Error message for Helpers

  constructor(private readonly basketService: BasketService, private readonly needService: NeedService) {}

  ngOnInit(): void {
    this.getBasket();

    // Listen for notifications from the shared service
    this.basketService.notify$.subscribe(() => {
      this.getBasket();
    });
  }

  getBasket(): void {
    this.basketService.getBasket().subscribe((basket) => {
      this.basket = basket;
    });
  }

  editBasketNeed(need: Need, quantity: number): void {
    const quantityStr = this.quantityToSet?.toString();
    
    if (!quantityStr || !/^\d+$/.test(quantityStr) || quantity > need.quantity) {
      this.editErrorMessage = 'INVALID QUANTITY';
      return;
    } else if (quantity == 0) {
      this.removeFromBasket(need);
    } else {
      need.quantity = quantity;
      this.basketService.editBasketNeed(need).subscribe(
        response => {
          this.basketService.notifyBasket();
          this.basketService.notifyCheckout();
        },
        error => {
          // Handle error response here
          console.error('Error editing basket need:', error);
        }
      );
      }
    this.selectedNeed = null;
  }

  showEditModal(need: Need): void {
    this.quantityToSet = need.quantity;
    this.needService.getNeed(need.name).subscribe((cupboardNeed) => {
      if (cupboardNeed == null) {
        this.selectedNeed = need;
      } else {
        this.selectedNeed = cupboardNeed;
      }
    });
  }

  cancel(): void {
    this.selectedNeed = null; // Hide modal without adding
  }

  removeFromBasket(need: Need): void {
    this.basketService.removeFromBasket(need.name).subscribe((response) => {
      this.basketService.notifyBasket();
      this.basketService.notifyCheckout();  
    });
    this.basket = this.basket.filter((h) => h.name !== need.name);
  }

  increaseValue() {
    if (this.selectedNeed == null) {
      return;
    }
    if (this.quantityToSet < 0) {
      this.quantityToSet = 0;
    } else if (this.quantityToSet < this.selectedNeed.quantity) {
      this.quantityToSet++;
    } else {
      this.quantityToSet = this.selectedNeed.quantity;
    }
    this.editErrorMessage = '';
  }

  decreaseValue() {
    if (this.selectedNeed == null) {
      return;
    }
    if (this.quantityToSet > 0) {
      if (this.quantityToSet > this.selectedNeed.quantity) {
        this.quantityToSet = this.selectedNeed.quantity;
      } else {
        this.quantityToSet--;
      }
    } else {
      this.quantityToSet = 0;
    }
    this.editErrorMessage = '';
  }
}
