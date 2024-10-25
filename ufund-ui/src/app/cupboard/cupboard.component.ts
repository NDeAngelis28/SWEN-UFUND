import { Component, OnInit } from '@angular/core';
import { Need } from '../need';
import { NeedService } from '../need.service';
import { BasketService } from '../basket.service';
import { User } from '../user';

@Component({
  selector: 'app-cupboard',
  templateUrl: './cupboard.component.html',
  styleUrls: ['./cupboard.component.css'],
})
export class CupboardComponent implements OnInit {
  cupboard: Need[] = [];
  selectedNeed: Need | null = null; // Track the selected need for modal
  quantityToAdd: number = 1; // Track quantity to add
  admin: boolean = false; // track if admin
  loggedIn: boolean = false;

  constructor(
    private needService: NeedService,
    private basketService: BasketService
  ) {}

  ngOnInit(): void {
    this.getCupboard();
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user.username == 'admin') {
          this.admin = true;
          this.loggedIn = true;
        } else if (user.username != null && user.username != 'admin') {
          this.loggedIn = true;
        }
      },
      (error) => {
        console.error('Failed to fetch user:', error);
        this.admin = false;
        this.loggedIn = false;
      }
    );
  }

  getCupboard(): void {
    this.needService
      .getCupboard()
      .subscribe((cupboard) => (this.cupboard = cupboard));
  }

  add(
    name: string,
    cost: number,
    quantity: number,
    type: String,
    description: String
  ): void {
    name = name.trim();
    if (!name) {
      return;
    }
    this.needService
      .addNeed({ name, cost, quantity, type, description } as Need)
      .subscribe((need) => {
        this.cupboard.push(need);
      });
  }

  update(need: Need): void {
    this.cupboard = this.cupboard.filter((h) => h !== need);
    this.needService.updateNeed(need).subscribe();
  }

  delete(need: Need): void {
    this.cupboard = this.cupboard.filter((h) => h !== need);
    this.needService.deleteNeed(need.name).subscribe();
  }

  // Method to show the popup for adding to the basket
  promptQuantity(need: Need): void {
    this.selectedNeed = need;
    this.quantityToAdd = 1; // Reset quantity to 1
  }

  // Method to add the need to the basket
  addBasket(need: Need, quantity: number): void {
    this.selectedNeed = null; // Hide modal
    var ogQuant = need.quantity;
    need.quantity = quantity; // Set the quantity to the user-specified value
    this.basketService.addNeedBasket(need).subscribe();
    need.quantity = ogQuant;
  }

  cancel(): void {
    this.selectedNeed = null; // Hide modal without adding
  }

  increaseValue() {
    if (this.selectedNeed == null) {
      return;
    }
    if (this.quantityToAdd < this.selectedNeed.quantity) {
      this.quantityToAdd++;
    } else {
      this.quantityToAdd = this.selectedNeed.quantity;
    }
  }

  decreaseValue() {
    if (this.selectedNeed == null) {
      return;
    }
    if (this.quantityToAdd > 1) {
      if (this.quantityToAdd > this.selectedNeed.quantity) {
        this.quantityToAdd = this.selectedNeed.quantity;
      } else {
        this.quantityToAdd--;
      }
    } else {
      this.quantityToAdd = 1;
    }
  }
}
