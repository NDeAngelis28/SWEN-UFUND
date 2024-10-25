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
        console.error('Failed to fetch user:', error);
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

  edit(
    name: string,
    cost: number,
    quantity: number,
    type: String,
    description: String
  ): void {
    name = name.trim();

    if (
      isNaN(cost) ||
      cost <= 0 ||
      quantity <= 0 ||
      !type.trim() ||
      !description.trim()
    ) {
      this.errorMessage = 'Please fill out all fields correctly.';
      return;
    }

    this.errorMessage = '';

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
