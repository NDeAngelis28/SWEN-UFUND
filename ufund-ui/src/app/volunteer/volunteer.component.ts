import { Component } from '@angular/core';
import { VolunteerBlock } from '../volunteerBlock';
import { VolunteerService } from '../volunteer.service';
import { BasketService } from '../basket.service';
import { User } from '../user';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-volunteer',
  templateUrl: './volunteer.component.html',
  styleUrl: './volunteer.component.css'
})
export class VolunteerComponent {
  volunteerTimes: VolunteerBlock[] = [];
  admin: boolean = false;
  username: string = '';
  loggedIn: boolean = false;
  editBlock: VolunteerBlock | null = null;
  newMax: number | null = null;
  showAddBlock: boolean = false;
  errorMessage: string = '';
  editErrorMessage: string = '';
  private fragment: string | null = null;

  constructor(
    private readonly volunteerBlockService: VolunteerService,
    private readonly basketService: BasketService,
    private readonly route: ActivatedRoute
  ) {}

  ngOnInit() {
    this.initializeVolunteerTimes();
    this.initializeRouteFragment();
    this.initializeUser();
  }

  ngAfterViewChecked() {
    this.scrollToFragment();
  }

  initializeVolunteerTimes(): void {
    this.getVolunteerTimes();
  }

  initializeRouteFragment(): void {
    this.route.fragment.subscribe(fragment => {
      this.fragment = fragment;
    });
  }

  initializeUser(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
        this.setUser(user);
      },
      () => {
        this.resetUserState();
      }
    );
  }

  getVolunteerTimes(): void {
    this.volunteerBlockService.getAllBlocks().subscribe((volunteerTimes: VolunteerBlock[]) => {
      this.volunteerTimes = this.sortVolunteerBlocks(volunteerTimes);
    });
  }

  sortVolunteerBlocks(blocks: VolunteerBlock[]): VolunteerBlock[] {
    return blocks.sort((a, b) => (a.date === b.date ? a.startTime - b.startTime : a.date - b.date));
  }

  scrollToFragment(): void {
    if (this.fragment) {
      const element = document.getElementById(this.fragment);
      if (element) {
        element.scrollIntoView({ behavior: 'smooth' });
        this.fragment = null; // Clear after scrolling to prevent repeated scrolling
      }
    }
  }

  setUser(user: User): void {
    if (user.username === 'admin') {
      this.admin = true;
    }
    if (user.username) {
      this.loggedIn = true;
      this.username = user.username;
    }
  }

  resetUserState(): void {
    this.admin = false;
    this.loggedIn = false;
    this.username = '';
  }

  formatDate(date: number): string {
    const dateString = date.toString();
    const year = dateString.substring(0, 4);
    const month = dateString.substring(4, 6);
    const day = dateString.substring(6, 8);
    return `${year}/${month}/${day}`;
  }

  formatTime(time: number): string {
    let endtime = time + 1;
    let endtimeStr = this.formatEndTime(endtime);
    return time > 12 ? `${time - 12}:00pm - ${endtimeStr}` : `${time}:00am - ${endtimeStr}`;
  }

  formatEndTime(endtime: number): string {
    if (endtime >= 24) {
      return `${endtime - 24}:00am`;
    } else if (endtime > 12) {
      return `${endtime - 12}:00pm`;
    } else {
      return `${endtime}:00am`;
    }
  }

  validateInput(
    yearStr: string,
    monthStr: string,
    dayStr: string,
    startTimeStr: string,
    maxVolsStr: string
  ): boolean {
    if ([yearStr, monthStr, dayStr, startTimeStr, maxVolsStr].some(val => val === '')) {
      this.errorMessage = 'Invalid Input';
      return false;
    }
    if (![yearStr, monthStr, dayStr, startTimeStr, maxVolsStr].every(val => /^\d+$/.test(val))) {
      this.errorMessage = 'Invalid numerical character in form';
      return false;
    }
    return true;
  }

  add(
    yearStr: string,
    monthStr: string,
    dayStr: string,
    startTimeStr: string,
    maxVolsStr: string
  ): void {
    if (!this.validateInput(yearStr, monthStr, dayStr, startTimeStr, maxVolsStr)) {
      return;
    }

    const { year, month, day, startTime, maxVols, date } = this.calculateDateDetails(
      yearStr,
      monthStr,
      dayStr,
      startTimeStr,
      maxVolsStr
    );

    if (this.isInvalidDate(year, month, day, startTime, maxVols)) {
      this.errorMessage = 'Invalid numerical input';
      return;
    }

    if (this.isPastDate(year, month, day, startTime)) {
      this.errorMessage = 'Date/Time has already passed';
      return;
    }

    if (this.isDuplicateBlock(date, startTime)) {
      this.errorMessage = 'This volunteer time already exists...';
    } else {
      this.createVolunteerBlock(date, startTime, maxVols);
    }
    this.showAddBlock = false;
  }

  calculateDateDetails(
    yearStr: string,
    monthStr: string,
    dayStr: string,
    startTimeStr: string,
    maxVolsStr: string
  ): { year: number; month: number; day: number; startTime: number; maxVols: number; date: number } {
    const year = Number(yearStr);
    const month = Number(monthStr);
    const day = Number(dayStr);
    const startTime = Number(startTimeStr);
    const maxVols = Number(maxVolsStr);
    const date = year * 10000 + month * 100 + startTime;
    return { year, month, day, startTime, maxVols, date };
  }

  isInvalidDate(year: number, month: number, day: number, startTime: number, maxVols: number): boolean {
    return (
      year.toString().length !== 4 || month < 1 || month > 12 || day < 1 || day > 31 || startTime < 1 || startTime > 24 || maxVols < 1
    );
  }

  isPastDate(year: number, month: number, day: number, startTime: number): boolean {
    const currentDate = new Date();
    return (
      year < currentDate.getFullYear() ||
      (year === currentDate.getFullYear() && month < currentDate.getMonth() + 1) ||
      (year === currentDate.getFullYear() && month === currentDate.getMonth() + 1 && day < currentDate.getDate()) ||
      (year === currentDate.getFullYear() &&
        month === currentDate.getMonth() + 1 &&
        day === currentDate.getDate() &&
        startTime <= currentDate.getHours())
    );
  }

  isDuplicateBlock(date: number, startTime: number): boolean {
    return !!this.volunteerTimes.find(volunteerTime => volunteerTime.date === date && volunteerTime.startTime === startTime);
  }

  createVolunteerBlock(date: number, startTime: number, maxVols: number): void {
    const newBlock = { date, startTime, maxVols, signedUp: [] };
    this.volunteerBlockService.add(newBlock).subscribe(volunteerBlock => {
      this.volunteerTimes.push(volunteerBlock);
    });
  }

  showModal(){
    this.errorMessage = '';
    this.showAddBlock = true;
  }

  hideModal(){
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
