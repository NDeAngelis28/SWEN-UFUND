import { Component, OnInit, Renderer2 } from '@angular/core';
import { BasketService } from '../basket.service';
import { Need } from '../need';

@Component({
  selector: 'app-checkout',
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.css'
})
export class CheckoutComponent implements OnInit {
  basketEmpty: boolean = true;
  errorMessage: string = '';
  showCheckout: boolean = false;
  issues: boolean = false;
  basket: Need[] = [];
  total: number = 0;

  constructor(private basketService: BasketService, private renderer: Renderer2) { }

  checkout() {
    this.basketService.checkout().subscribe((response) => {
          this.basketEmpty = true;
          // Notify Funding Basket component to update
          this.basketService.notifyBasket();
      }
  );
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

  fix() {
    this.checkout();
    this.updateTotal();
  }

  showCheckoutModal(): void {
    this.showCheckout = true;

    // this.basket.forEach(need => {
    //   if (need.type === 'Completed') {
    //     console.log('true! ' + need.name);
    //     const element = this.renderer.selectRootElement(`#${need.name}`, true);
    //     this.renderer.setStyle(element, 'backgroundColor', 'red');
    //   }
    // });
  }
}
