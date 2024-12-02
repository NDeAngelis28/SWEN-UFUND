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
  totalDonation$: string = '0';

  constructor(private readonly donationService: DonationService) {}

  ngOnInit(): void {
    this.getTopDonators();
    this.getTotalDonations();
  }

  getTopDonators(): void {
    this.donationService.getDonators().subscribe((donators) => {
      // Sort the donators array
      console.log(donators);
      this.topDonators = donators;
      this.topDonators.sort((a, b) => b.donations - a.donations);
      this.topDonators = this.topDonators.slice(0, 5); // Get Top 5

    });
  }

  getTotalDonations(): void {
    this.donationService.getTotalDonations().subscribe((result) => {
      console.log(result);
      let str = result.toString();
      this.totalDonation$ = parseFloat(str).toFixed(2);
    });
  }
}
