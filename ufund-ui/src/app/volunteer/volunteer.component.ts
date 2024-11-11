import { Component } from '@angular/core';
import { VolunteerBlock } from '../volunteerBlock';
import { VolunteerBlockService } from '../volunteer.service';
import {BasketService } from '../basket.service';
import { User } from '../user';

@Component({
  selector: 'app-volunteer',
  templateUrl: './volunteer.component.html',
  styleUrl: './volunteer.component.css'
})

export class VolunteerComponent {
  volunteerTimes: VolunteerBlock[] = [];
  admin: boolean  = false;
  loggedIn: boolean = false;
  block: VolunteerBlock | null = null;


  constructor(
    private volunteerBlockService: VolunteerBlockService,
    private basketService: BasketService
  ){}

  ngOnInit() {
    this.getVolunteerTimes();
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user.username == 'admin') {
          this.admin = true;
          this.loggedIn = true;
        } else if (user.username != null && user.username != 'admin') {
          this.loggedIn = true;
        }
      },
      (error) => {
        console.error('Failed to fetch user:', error);
        this.admin = false;
        this.loggedIn = false;
      }
    );
  }

  getVolunteerTimes(): void {
    this.volunteerBlockService.getVolunteerTimes().subscribe((volunteerTimes: VolunteerBlock[]) => {
      console.log('Volunteer Times:', volunteerTimes); 
      this.volunteerTimes = volunteerTimes;
    });
  }

  add(
    date: number,
    startTime: number,
    maxVols: number,
    signedUp: string[]
  ){
    if(this.volunteerTimes.find((volunteerTime) => volunteerTime.date === date && volunteerTime.startTime === startTime)){
      console.log('This volunteer time already exists...');
    }else{
      this.volunteerBlockService.addVolunteerBlock({date, startTime, maxVols, signedUp} as VolunteerBlock)
      .subscribe((volunteerBlock) => {
        this.volunteerTimes.push(volunteerBlock);
      });
    }
  }

/** 
  signup(
    name: string,
    date: number,
    startTime: number
  ){
    this.block = this.volunteerTimes.find((volunteerTime) => volunteerTime.date === date && volunteerTime.startTime === startTime);
  }
  */
 
  delete(){

  }
  // delete

}




