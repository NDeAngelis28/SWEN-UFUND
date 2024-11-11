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
  filtered: Need[] = [];
  selectedNeed: Need | null = null; // Track the selected need for modal
  quantityToAdd: number = 1; // Track quantity to add
  search: string = '';
  active_button: number = 2;
  admin: boolean = false; // Track if the user is an admin
  loggedIn: boolean = false;
  showAddNeed: boolean = false; // Track if the Add Need modal should be visible
  errorMessage: string = ''; // Track add error message for Admins
  addErrorMessage: string = ''; // Error message for Helpers
  search_placeholder: string = 'Select a Way to Search';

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

  // Fetch cupboard items
  getCupboard(): void {
    this.needService.getCupboard().subscribe((cupboard) => {
      this.cupboard = cupboard;
      this.filtered = cupboard;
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
    var errors: boolean = false;
    var nameTaken: boolean = true;

    // Ensure all fields are filled

    const needName = document.getElementById('need-name');
    nameTaken = (this.cupboard.find((need) => need.name == name) != null);
    if (!name || nameTaken) {
      if (nameTaken) {
        this.errorMessage = 'This need name already exists...';
      }
      if (needName) {
        needName.style.border = '1px solid red';
      }
      errors = true;
    }  else {
      if (needName) {
        needName.style.border = '';
      }
    }

    const needCost = document.getElementById('need-cost');
    if (isNaN(cost) || cost <= 0) {
      if (needCost) {
        needCost.style.border = '1px solid red';
      }
      errors = true;
    } else {
      if (needCost) {
        needCost.style.border = '';
      }
    }

    const needQuan = document.getElementById('need-quantity');
    if (quantity <= 0 || isNaN(quantity)) {
      if (needQuan) {
        needQuan.style.border = '1px solid red';
      }
      errors = true;
    } else {
      if (needQuan) {
        needQuan.style.border = '';
      }
    }

    const needType = document.getElementById('need-type');
    if (!type.trim()) {
      if (needType) {
        needType.style.border = '1px solid red';
      }
      errors = true;
    } else {
      if (needType) {
        needType.style.border = '';
      }
    }

    const needDesc = document.getElementById('need-desc');
    if (!description) {
      if (needDesc) {
        needDesc.style.border = '1px solid red';
      }
      errors = true;
    } else {
      if (needDesc) {
        needDesc.style.border = '';
      }
    }
    
    if (nameTaken) {
      return;
    } else if (errors) {
      this.errorMessage = 'Please fill out all fields correctly.'; // Set error message
      return;
    }

    // Clear the error message if validation passes
    this.errorMessage = '';

    // Proceed with adding the need
    this.needService
      .addNeed({ name, cost, quantity, type, description } as Need)
      .subscribe((need) => {
        this.cupboard.push(need);
        this.hideAddNeedModal(); // Close the modal after adding the need
      });
    this.reloadCupboard();
  }

  // Show the Add Need modal (only for admins)
  showAddNeedModal(): void {
    this.showAddNeed = true;
  }

  hideAddNeedModal(): void {
    this.showAddNeed = false;
  }

  delete(need: Need): void {
    this.cupboard = this.cupboard.filter((h) => h !== need);
    this.needService.deleteNeed(need.name).subscribe();
    this.reloadCupboard();
  }

  // Show the quantity prompt for adding to the basket
  promptQuantity(need: Need): void {
    this.addErrorMessage = '';
    this.selectedNeed = need;
    this.quantityToAdd = 1; // Reset quantity to 1
  }

  addBasket(need: Need, quantity: number): void {
    const quantityStr = this.quantityToAdd?.toString();
    
    if (!quantityStr || !/^\d+$/.test(quantityStr) || quantity > need.quantity || quantity <= 0) {
      this.addErrorMessage = "INVALID QUANTITY!";
      this.quantityToAdd = 1;
      return;
    }
    var ogQuant = need.quantity;
    need.quantity = quantity; // Set the quantity to the user-specified value
    this.basketService.addNeedBasket(need).subscribe((result) => {
      if (result == null) {
        this.selectedNeed = null; // Hide modal
      } else if (result.type === 'Failed') {
        this.addErrorMessage = "This need is already in your basket!\nYou can edit quantity to fund in your basket!";
      }
    });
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

  reloadCupboard(): void {
    if (this.search.toLowerCase().trim() != '') {
      this.searchCupboard();
    } else {
      this.filtered = this.cupboard;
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
    if (this.active_button == n) {
      return;
    } else {
      this.active_button = n; // Set active search method
      if (n == 0) {
        this.search_placeholder = 'Search By Name';
      } else {
        this.search_placeholder = 'Search By Type';
      }
      this.searchCupboard(); // Re-apply search filter based on updated button
    }
  }
}
