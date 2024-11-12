import { Component } from '@angular/core';
import { VolunteerBlock } from '../volunteerBlock';
import { VolunteerService } from '../volunteer.service';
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
  username: string = '';
  loggedIn: boolean = false;
  block: VolunteerBlock | null = null;
  showAddBlock: boolean = false;
  errorMessage: string = '';


  constructor(
    private volunteerBlockService: VolunteerService,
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
          this.username = this.username;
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
    this.volunteerBlockService.getAllBlocks().subscribe((volunteerTimes: VolunteerBlock[]) => {
      // Sort by date, then by startTime if dates are the same
      this.volunteerTimes = volunteerTimes.sort((a, b) => {
        if (a.date === b.date) {
          return a.startTime - b.startTime;
        }
        return a.date - b.date;
      });
      console.log('Sorted Volunteer Times:', this.volunteerTimes);
    });
  }

  formatDate(date: number): string {
    const dateString = date.toString();
    const year = dateString.substring(0, 4);
    const month = dateString.substring(4, 6);
    const day = dateString.substring(6, 8);
    return `${year}/${month}/${day}`;
  }

  formatTime(time: number): string {
    var endtime = time + 1;
    var endtimeStr;
    if (endtime >= 24) {
      endtimeStr = `${endtime - 24}:00am`;
    } else if (endtime > 12) {
      endtimeStr = `${endtime - 12}:00pm`;
    } else {
      endtimeStr = `${endtime}:00am`;
    }
    if (time > 12) {
      return (`${(time - 12)}:00pm til ${endtimeStr}`);
    } else {
      return (`${time}:00am til ${endtimeStr}`);
    }
  }

  showModal(){
    this.showAddBlock = true;
    console.log("pressed");
  }

  hideModal(){
    this.showAddBlock = false;
  }

  add(
    date: number,
    startTime: number,
    maxVols: number
  ){
    if(this.volunteerTimes.find((volunteerTime) => volunteerTime.date === date && volunteerTime.startTime === startTime)){
      console.log('This volunteer time already exists...');
    }else{
      const newBlock = {
        date,
        startTime,
        maxVols,
        signedUp:[]
      }

      this.volunteerBlockService.add(newBlock)
      .subscribe((volunteerBlock) => {
        this.volunteerTimes.push(volunteerBlock);
      });
    }
    this.showAddBlock = false;
  }


  signUp(volunteerBlock: VolunteerBlock) {
    if (!volunteerBlock.signedUp.includes(this.username)) {
      volunteerBlock.signedUp.push(this.username);
      this.volunteerBlockService.signUp(volunteerBlock).subscribe(
        (updatedBlock) => {
          volunteerBlock.signedUp = updatedBlock.signedUp;
        },
        (error) => console.error('Failed to update volunteer block:', error)
      );
    }
  }

  unsignUp(volunteerBlock: VolunteerBlock) {
    const index = volunteerBlock.signedUp.indexOf(this.username);

    if (index !== -1) {
      volunteerBlock.signedUp.splice(index, 1);
      console.log(`${this.username} has been removed from the sign-up.`);
    } else {
      volunteerBlock.signedUp.push(this.username);
      console.log(`${this.username} signed up successfully!`);
    }
  }

  delete(block: VolunteerBlock){
    this.volunteerTimes = this.volunteerTimes.filter((h) => h !== block);
    this.volunteerBlockService.delete(block.date, block.startTime).subscribe();

  }

  // delete

}




