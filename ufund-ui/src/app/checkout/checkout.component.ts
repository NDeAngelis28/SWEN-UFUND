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
}
