import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Location } from '@angular/common';

import { Need } from '../need';
import { NeedService } from '../need.service'; // Service to fetch need data

@Component({
  selector: 'app-need-detail',
  templateUrl: './need-detail.component.html',
  styleUrls: ['./need-detail.component.css'],
})
export class NeedDetailComponent implements OnInit {
  need: Need | undefined;

  constructor(
    private route: ActivatedRoute, // To get the route parameter
    private needService: NeedService, // To fetch the need data
    private location: Location // To navigate back
  ) {}

  ngOnInit(): void {
    this.getNeed();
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
}
