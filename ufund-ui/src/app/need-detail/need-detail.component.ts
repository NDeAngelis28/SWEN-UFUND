import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Location } from '@angular/common';

import { Need } from '../need';
import { NeedService } from '../need.service'; // Service to fetch need data
import { BasketService } from '../basket.service';
import { User } from '../user';




@Component({
  selector: 'app-need-detail',
  templateUrl: './need-detail.component.html',
  styleUrls: ['./need-detail.component.css']
})
export class NeedDetailComponent implements OnInit {
  need: Need | undefined;
  admin: boolean = false;
  helper: boolean = false;
  showEditNeed: boolean = false; // Track if the edit Need modal should be visible
  errorMessage: String = '';
  showAddNeed: boolean  = false;
  quantityToAdd: number = 1;
  maxToAdd: number = 0;

  constructor(
    private route: ActivatedRoute, // To get the route parameter
    private needService: NeedService, // To fetch the need data
    private location: Location, // To navigate back
    private basketService: BasketService,
   
  ) {}

  ngOnInit(): void {
    this.getNeed();
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user.username == 'admin') {
          this.admin = true;
        } else {
          this.helper = true;
        }
      },
      (error) => {
        console.error('Failed to fetch user:', error);
        this.admin = false;
        this.helper = false;
      }
    );
  }

  getNeed(): void {
    const name = this.route.snapshot.paramMap.get('name');
    if (name) {
      this.needService.getNeed(name).subscribe((need) => (this.need = need));
    }
  }

  goBack(): void{
    this.location.back();
  }

  showEditNeedModal(): void {
    this.showEditNeed = true;
  }

  hideEditNeedModal(): void {
    this.showEditNeed = false;
  }


  showAddNeedModal(): void {
    this.showAddNeed = true;
  }

  hideAddNeedModal(): void {
    console.log("hideAddNeed");
    this.showAddNeed = false;
  }
  increaseValue() {
    if (this.need == null) {
      return;
    }
    if (this.quantityToAdd < this.need.quantity) {
      this.quantityToAdd++;
    } else {
      this.quantityToAdd = this.need.quantity;
    }
  }
  
  decreaseValue(): void{
    if (this.need == null) {
      return;
    }
    if (this.quantityToAdd > 1) {
      if (this.quantityToAdd > this.need.quantity) {
        this.quantityToAdd = this.need.quantity;
      } else {
        this.quantityToAdd--;
      }
    } else {
      this.quantityToAdd = 1;
    }
  }


  

  addNeedToBasket(quantityToAdd: number): void {
    if(this.helper && this.need){
        var ogQuant = this.need.quantity;
        this.need.quantity = quantityToAdd; // Set the quantity to the user-specified value
        this.basketService.addNeedBasket(this.need).subscribe();
        this.need.quantity = ogQuant;
        this.hideAddNeedModal();
        this.goBack();
    }
  }
  


  edit(
    name: string,
    cost: number,
    quantity: number,
    type: String,
    description: String
  ): void {
    name = name.trim();
    var errors: boolean = false;

    if (!name) {
      return;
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

    if (errors) {
      this.errorMessage = 'Please fill out all fields correctly.'; // Set error message
      return;
    }

    this.errorMessage = '';
    cost = Number(cost.toFixed(2));
    this.needService
      .updateNeed({ name, cost, quantity, type, description } as Need)
      .subscribe((updatedNeed) => {
        if (this.need) {
          // Safely update the need if it exists
          Object.assign(this.need, updatedNeed);
        }
        this.hideEditNeedModal();
      });
  }
}