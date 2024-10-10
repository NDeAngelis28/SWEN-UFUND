import { Component } from '@angular/core';
import { Need } from '../need';
import { NeedService } from '../need.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent {
  cupboard: Need[] = [];

  constructor(private needService: NeedService) { }

  ngOnInit(): void {
    this.getCupboard();
  }

  getCupboard(): void {
    this.needService.getCupboard()
      .subscribe(cupboard => this.cupboard = cupboard.slice(0, 5));
  }

}
