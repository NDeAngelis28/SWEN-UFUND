import { Component, OnInit, AfterViewInit } from '@angular/core';
import { VolunteerBlock } from '../volunteerBlock';
import { VolunteerService } from '../volunteer.service';
import {BasketService } from '../basket.service';
import { User } from '../user';
import { ActivatedRoute } from '@angular/router';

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
  editBlock: VolunteerBlock | null = null;
  newMax: number | null = null;
  showAddBlock: boolean = false;
  errorMessage: string = '';
  editErrorMessage: string = '';
  private fragment: string | null = null;


  constructor(
    private volunteerBlockService: VolunteerService,
    private basketService: BasketService,
    private route: ActivatedRoute
  ) {}

  ngOnInit() {
    this.getVolunteerTimes();
    this.route.fragment.subscribe(fragment => {
      this.fragment = fragment;
    });
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user.username == 'admin') {
          this.admin = true;
          this.loggedIn = true;
        } else if (user.username != null && user.username != 'admin') {
          this.loggedIn = true;
          this.username = user.username;
        }
      },
      (error) => {
        this.admin = false;
        this.loggedIn = false;
      }
    );
  }

  ngAfterViewChecked() {
    this.route.fragment.subscribe(fragment => {
      if (this.fragment) {
        const element = document.getElementById(this.fragment);
        if (element) {
          element.scrollIntoView({ behavior: 'smooth' });
          this.fragment = null; // Clear after scrolling to prevent repeated scrolling
        }
      }
    });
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
      return (`${(time - 12)}:00pm - ${endtimeStr}`);
    } else {
      return (`${time}:00am - ${endtimeStr}`);
    }
  }

  showModal(){
    this.errorMessage = '';
    this.showAddBlock = true;
  }

  hideModal(){
    this.showAddBlock = false;
  }

  add(
    yearStr: string,
    monthStr: string,
    dayStr: string,
    startTimeStr: string,
    maxVolsStr: string
  ){
    if (yearStr == "" || monthStr == "" || dayStr == "" || startTimeStr == "" || maxVolsStr == "") {
      this.errorMessage = 'Invalid Input';
      return;
    }

    if (!/^\d+$/.test(yearStr) || !/^\d+$/.test(monthStr) || !/^\d+$/.test(dayStr) || !/^\d+$/.test(startTimeStr) || !/^\d+$/.test(maxVolsStr)) {
      this.errorMessage = 'Invalid numerical character in form';
      return;
    }

    const current_date = new Date();
    const year = Number(yearStr);
    const month = Number(monthStr);
    const day = Number(dayStr);
    const startTime = Number(startTimeStr);
    const maxVols = Number(maxVolsStr);
    const date = year * 10000 + month * 100 + startTime;

    // Checks if invalid date was entered
    if (year.toString().length != 4 || month < 1 || month > 12 || day < 1 || day > 31 || startTime < 1 || startTime > 24 || maxVols < 1) {
      this.errorMessage = 'Invalid numerical input';
      return;
    }
    console.log("CUR DATE: " + current_date + " AND HOUR IS " + current_date.getHours())
    // Checks if date has already passed
    if (year < current_date.getFullYear() || 
    (year === current_date.getFullYear() && month < (current_date.getMonth() + 1)) || 
    (year === current_date.getFullYear() && month === (current_date.getMonth() + 1) && day < current_date.getDate()) ||
    (year === current_date.getFullYear() && month === (current_date.getMonth() + 1) && day === current_date.getDate() && startTime <= current_date.getHours()))  {
      this.errorMessage = 'Date/Time has already passed';
      return;  
    }

    if(this.volunteerTimes.find((volunteerTime) => volunteerTime.date === date && volunteerTime.startTime === startTime)){
      this.errorMessage = 'This volunteer time already exists...';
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
      this.volunteerBlockService.signUp(volunteerBlock).subscribe();
    }
  }

  unsignUp(volunteerBlock: VolunteerBlock) {
    const index = volunteerBlock.signedUp.indexOf(this.username);

    if (index !== -1) {
      volunteerBlock.signedUp.splice(index, 1);
      this.volunteerBlockService.removeSignUp(volunteerBlock.date * 100 + volunteerBlock.startTime).subscribe();
    }
  }

  delete(block: VolunteerBlock) {
    this.volunteerTimes = this.volunteerTimes.filter((h) => h !== block);
    this.volunteerBlockService.delete(block.date, block.startTime).subscribe();

  }

  edit() {
    if (this.editBlock == null || this.newMax == null) {
      this.hideEditModal();
      return;
    } else if (this.newMax <= 0) {
      this.editErrorMessage = 'INVALID QUANTITY';
      return;
    }

    this.editBlock.maxVols = this.newMax;
    this.volunteerBlockService.editBlock(this.editBlock).subscribe((res) => {
      if (res != null && this.editBlock != null) {
        this.editBlock.signedUp = res.signedUp;
      }
      this.editBlock = null;
      this.newMax = null;    
    });
  }

  showEditModal(block: VolunteerBlock) {
    this.editBlock = block;
    this.newMax = block.maxVols;
  }

  hideEditModal() {
    this.editBlock = null;
    this.newMax = null;
  }

  increaseValue() {
    if (this.editBlock == null || this.newMax == null) {
      return;
    }
    if (this.newMax < 0) {
      this.newMax = 0;
      return;
    } else {
      this.newMax++;
    }
    this.editErrorMessage = '';
  }

  decreaseValue() {
    if (this.editBlock == null || this.newMax == null) {
      return;
    }
    if (this.newMax > 1) {
        this.newMax--;
    } else {
      this.newMax = 1;
    }
    this.editErrorMessage = '';
  }
}
