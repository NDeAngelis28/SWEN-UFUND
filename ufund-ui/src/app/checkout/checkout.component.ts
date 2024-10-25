import { Component, OnInit } from '@angular/core';
import { BasketService } from '../basket.service';

@Component({
  selector: 'app-checkout',
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.css'
})
export class CheckoutComponent implements OnInit {
  basketEmpty: boolean = true;

  constructor(private basketService: BasketService) { }

  checkout() {
    this.basketService.checkout().subscribe((response) => {
          this.basketEmpty = true;
          // Notify Funding Basket component to update
          this.basketService.notifyBasket();
      }
  );
  }

  ngOnInit(): void {
    this.basketService.basketCount$.subscribe(count => {
      if (count > 0) {
        this.basketEmpty = false;
      } else {
        this.basketEmpty = true;
      }
    });
  }
}
