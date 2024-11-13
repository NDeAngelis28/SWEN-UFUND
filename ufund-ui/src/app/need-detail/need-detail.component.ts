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
  styleUrls: ['./need-detail.component.css'],
})
export class NeedDetailComponent implements OnInit {
  need: Need | undefined;
  admin: boolean = false;
  showEditNeed: boolean = false; // Track if the edit Need modal should be visible
  errorMessage: String = '';

  constructor(
    private route: ActivatedRoute, // To get the route parameter
    private needService: NeedService, // To fetch the need data
    private location: Location, // To navigate back
    private basketService: BasketService
  ) {}

  ngOnInit(): void {
    this.getNeed();
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user.username == 'admin') {
          this.admin = true;
        }
      },
      (error) => {
        this.admin = false;
      }
    );
  }

  getNeed(): void {
    const name = this.route.snapshot.paramMap.get('name');
    if (name) {
      this.needService.getNeed(name).subscribe((need) => (this.need = need));
    }
  }

  goBack(): void {
    this.location.back();
  }

  showEditNeedModal(): void {
    this.showEditNeed = true;
  }

  hideEditNeedModal(): void {
    this.showEditNeed = false;
  }

  isValidInput(input: String): boolean{
    const regex = /^[A-Za-z0-9]+$/
    return regex.test(input.toString());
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
    const maxSafeInt = 2147483647; // javas max safe number, typescripts is larger 
  

    const needCost = document.getElementById('need-cost');
    if (isNaN(cost) || cost <= 0 || cost > maxSafeInt) {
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
    if (quantity <= 0 || isNaN(quantity) || quantity > maxSafeInt) {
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
    } 
    if(!(this.isValidInput(type.trim()))){
      if (needType) {
        needType.style.border = '1px solid red';
      }
     
      errors = true;
      
      
    }
    else {
      if (needType) {
        needType.style.border = '';
      }
    }

    const needDesc = document.getElementById('need-desc');
    if (!description || !(this.isValidInput(description))) {
      if (needDesc) {
        needDesc.style.border = '1px solid red';
      }
      errors = true;
    } 
    else {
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
