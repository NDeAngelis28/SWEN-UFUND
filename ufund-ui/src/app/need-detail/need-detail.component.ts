import { Component, OnInit } from '@angular/core';
import { Location } from '@angular/common';

import { Need } from '../need';

@Component({
  selector: 'app-need-detail',
  templateUrl: './need-detail.component.html',
  styleUrl: './need-detail.component.css'
})
export class NeedDetailComponent implements OnInit {
  need: Need | undefined;
  constructor(
    private location: Location
  ) {}

  ngOnInit(): void {
  }


  goBack(): void {
    this.location.back();
  }
}
