import { Component } from '@angular/core';

@Component({
  selector: 'app-volunteer',
  templateUrl: './volunteer.component.html',
  styleUrl: './volunteer.component.css'
})
export class VolunteerComponent {
  currentDate: string;
  

  constructor() {
    this.currentDate = '';
  }

  ngOnInit() {
    const date = new Date();
    this.currentDate = date.toLocaleDateString('en-US', {
      month: 'long', 
      day: 'numeric'
    });
  }

}




