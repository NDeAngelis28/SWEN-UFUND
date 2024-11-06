import { Component, OnInit, Renderer2 } from '@angular/core';
import { BasketService } from '../basket.service';
import { Need } from '../need';
import { NeedService } from '../need.service';

interface NeedWithFlag extends Need {
  isError?: boolean;
}

@Component({
  selector: 'app-checkout',
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.css'
})
export class CheckoutComponent implements OnInit {
  basketEmpty: boolean = true;
  tempNeed: Need | undefined;
  errorMessage: string = '';
  showCheckout: boolean = false;
  issues: boolean = false;
  basket: NeedWithFlag[] = [];
  total: number = 0;
  selectedNeed: Need | null = null; // Track the selected need for modal
  quantityToSet: number = 1; // Track quantity to add
  editErrorMessage: string = ''; // Error message for Helpers

  constructor(private basketService: BasketService, private needService: NeedService) { }

  checkout() {
    this.basketService.checkout().subscribe((response) => {
          this.basketEmpty = true;
          // Notify Funding Basket component to update
          this.basketService.notifyBasket();
      }
  );
  this.showCheckout = false;
  }

  ngOnInit(): void {
    this.basketService.getBasket().subscribe((basket) => {
      this.basket = basket;
      if (this.basket.length > 0) {
        this.basketEmpty = false;
      } else {
        this.basketEmpty = true;
      }
      this.updateTotal();
    });
  }

  hideCheckoutModal(): void {
    this.showCheckout = false;
  }

  updateTotal() {
    this.total = this.basket.reduce((acc, need) => acc + need.cost*need.quantity, 0);
  }


  showCheckoutModal(): void {
    this.showCheckout = true;
    this.errorMessage = '';
    this.issues = false;

    this.basket.forEach(need => {
      this.tempNeed = undefined;

      this.needService.getNeed(need.name).subscribe((cupboardNeed) => {
        this.tempNeed = cupboardNeed;

        if (need.type === 'Removed') {
          this.errorMessage += `Error: ${need.name}" is no longer needed!\n`;
          need.isError = true;
          this.issues = true;
        } else if (this.tempNeed) {
          if (need.quantity > this.tempNeed.quantity) {
            this.errorMessage += `Error: ${need.name}" only needs ${this.tempNeed.quantity}!\n`;
            need.isError = true;
            this.issues = true;
          }
        } else {
          need.isError = false;
        }
      });
    });
  }

  editBasketNeed(need: Need, quantity: number): void {
    if (quantity < 0 || quantity > need.quantity) {
      this.editErrorMessage = 'INVALID QUANTITY';
      return;
    } else if (quantity == 0) {
      this.removeFromBasket(need);
    } else {
      need.quantity = quantity;
      this.basketService.editBasketNeed(need).subscribe(
        response => {
          this.basketService.notifyBasket();
        },
        error => {
          // Handle error response here
          console.error('Error editing basket need:', error);
        }
      );
      }
    this.selectedNeed = null;
    this.showCheckoutModal();
  }

  showEditModal(need: Need): void {
    this.selectedNeed = need;
    this.hideCheckoutModal();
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
    this.showCheckoutModal();
  }

  removeFromBasket(need: Need): void {
    this.basket = this.basket.filter((h) => h.name !== need.name);
    this.basketService.removeFromBasket(need.name).subscribe();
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
