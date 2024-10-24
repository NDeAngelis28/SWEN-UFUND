import { Component, OnInit } from '@angular/core';
import { Need } from '../need';
import { NeedService } from '../need.service';
import { BasketService } from '../basket.service';

@Component({
  selector: 'app-cupboard',
  templateUrl: './cupboard.component.html',
  styleUrls: ['./cupboard.component.css'],
})
export class CupboardComponent implements OnInit {
  cupboard: Need[] = [];
  filtered: Need[] = [];
  selectedNeed: Need | null = null; // Track the selected need for modal
  quantityToAdd: number = 1; // Track quantity to add
  search: string = "";
  active_button: number = 2;

  constructor(
    private needService: NeedService,
    private basketService: BasketService
  ) {}

  ngOnInit(): void {
    this.getCupboard();
  }

  getCupboard(): void {
    this.needService
      .getCupboard()
      .subscribe((cupboard) => {
        this.cupboard = cupboard;
        this.filtered= cupboard; 
      });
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
      if (this.quantityToAdd > this.selectedNeed.quantity) {
        this.quantityToAdd = this.selectedNeed.quantity;
      } else {
        this.quantityToAdd--;
      }
    } else {
      this.quantityToAdd = 1;
    }
  }

  searchCupboard(): void {
    const searchTerm = this.search.toLowerCase().trim();

    if (this.active_button === 0) {
      // Search by Name
      this.filtered = this.cupboard.filter((need) =>
        need.name.toLowerCase().includes(searchTerm)
      );
    } else if (this.active_button === 1) {
      // Search by Type
      this.filtered = this.cupboard.filter((need) =>
        need.type.toLowerCase().includes(searchTerm)
      );
    }
  }

  change_search(n: number): void {
    if (this.active_button === n) {
      this.active_button = 2; // Deselect if clicked again
    } else {
      this.active_button = n; // Set active search method
    }

    this.searchCupboard(); // Re-apply search filter based on updated button
  }

}


