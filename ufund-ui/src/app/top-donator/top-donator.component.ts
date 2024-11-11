import { Component } from '@angular/core';

@Component({
  selector: 'app-top-donator',
  templateUrl: './top-donator.component.html',
  styleUrl: './top-donator.component.css',
})
export class TopDonatorComponent {
  ngOnInit(): void {
    this.getTopDonators;
    this.getTotalDonations;
    this.getUserDonations;
  }

  getTopDonators(): void {}

  getTotalDonations(): void {}

  getUserDonations(): void {}
}
