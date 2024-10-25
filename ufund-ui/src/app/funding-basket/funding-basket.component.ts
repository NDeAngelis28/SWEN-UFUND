import { Component, OnInit } from '@angular/core';
import { Need } from '../need';
import { BasketService } from '../basket.service';

@Component({
  selector: 'app-basket',
  templateUrl: './funding-basket.component.html',
  styleUrls: ['./funding-basket.component.css'],
})
export class FundingBasketComponent implements OnInit {
  basket: Need[] = [];
  selectedNeed: Need | null = null; // Track the selected need for modal

  constructor(private basketService: BasketService) {}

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
      const basketCount = this.basket.length;
      // Notify Checkout component to update
      this.basketService.updateBasketCount(basketCount);
    });
  }

  removeFromBasket(need: Need): void {
    this.basket = this.basket.filter((h) => h !== need);
    this.basketService.removeFromBasket(need.name).subscribe();
    const basketCount = this.basket.length;
    this.basketService.updateBasketCount(basketCount);
  }
}
