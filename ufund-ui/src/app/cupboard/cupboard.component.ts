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
  admin: boolean = false; // Track if the user is an admin
  showAddNeed: boolean = false; // Track if the Add Need modal should be visible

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
        }
      },
      (error) => {
        console.error('Failed to fetch user:', error);
        this.admin = false;
      }
    );
  }

  // Fetch cupboard items
  getCupboard(): void {
    this.needService
      .getCupboard()
      .subscribe((cupboard) => (this.cupboard = cupboard));
  }

  // Add a new need to the cupboard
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
        this.hideAddNeedModal(); // Close the modal after adding the need
      });
  }

  // Show the Add Need modal (only for admins)
  showAddNeedModal(): void {
    this.showAddNeed = true;
  }

  hideAddNeedModal(): void {
    this.showAddNeed = false;
  }

  update(need: Need): void {
    this.cupboard = this.cupboard.filter((h) => h !== need);
    this.needService.updateNeed(need).subscribe();
  }

  delete(need: Need): void {
    this.cupboard = this.cupboard.filter((h) => h !== need);
    this.needService.deleteNeed(need.name).subscribe();
  }

  // Show the quantity prompt for adding to the basket
  promptQuantity(need: Need): void {
    this.selectedNeed = need;
    this.quantityToAdd = 1; // Reset quantity to 1
  }

  addBasket(need: Need, quantity: number): void {
    this.selectedNeed = null; // Hide modal
    need.quantity = quantity; // Set the quantity to the user-specified value
    this.basketService.addNeedBasket(need).subscribe();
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
      this.quantityToAdd--;
    } else {
      this.quantityToAdd = 1;
    }
  }
}
