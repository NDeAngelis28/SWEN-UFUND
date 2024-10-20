import { Component, OnInit } from '@angular/core';

import { Need } from '../need';
import { NeedService } from '../need.service';

@Component({
  selector: 'app-cupboard',
  templateUrl: './cupboard.component.html',
  styleUrls: ['./cupboard.component.css'],
})
export class CupboardComponent implements OnInit {
  cupboard: Need[] = [];

  constructor(private needService: NeedService) {}

  ngOnInit(): void {
    this.getCupboard();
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

  addBasket(need: Need): void {
    this.cupboard = this.cupboard.filter((h) => h !== need);
    this.needService.addNeedBasket(need).subscribe();
  }
}
