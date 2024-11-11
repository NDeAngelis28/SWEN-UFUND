import { Component } from '@angular/core';
import { DonationService } from '../donation.service';
import { Donator } from '../donator';

@Component({
  selector: 'app-top-donator',
  templateUrl: './top-donator.component.html',
  styleUrl: './top-donator.component.css',
})
export class TopDonatorComponent {
  topDonators: Donator[] = [];

  constructor(private donationService: DonationService) {}

  ngOnInit(): void {
    this.getTopDonators;
    this.getTotalDonations;
    this.getUserDonations;
  }

  getTopDonators(): void {
    this.donationService.getDonators().subscribe((donators) => {
      // Sort the donators array
      this.topDonators = donators
        .sort((a, b) => b.donations - a.donations)
        .slice(0, 5); // Get the top 5
    });
  }

  getTotalDonations(): void {}

  getUserDonations(): void {}
}
