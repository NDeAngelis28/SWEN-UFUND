import { Component } from '@angular/core';
import { BasketService } from '../basket.service';
import { User } from '../user';
import { AppComponent } from '../app.component';
import { VolunteerBlock } from '../volunteer-block';
import { VolunteerService } from '../volunteer.service';
import { DonationService } from '../donation.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  loggedIn: boolean = false;
  errorMessage: string = "";
  donationAmt: string = '0';
  volunteerBlocks: VolunteerBlock[] = [];
  currentUser: string = '';

  constructor(
    private readonly appComponent: AppComponent,
    private readonly basketService: BasketService,
    private readonly volunteerBlockService: VolunteerService,
    private readonly donationService: DonationService
  ) {}

  ngOnInit(): void {
    this.basketService.getUser().subscribe(
      (user: User) => this.handleSuccessfulLogin(user),
      () => this.handleFailedLogin()
    );
  }

  isValidUsername(username: string): boolean {
    const regex = /^[A-Za-z0-9]*$/;
    return regex.test(username);
  }

  logIn(username: string): void {
    this.basketService.logIn(username).subscribe(
      () => this.handleSuccessfulLogin({ username } as User),
      error => this.handleError(error, username)
    );
  }

  signUp(username: string): void {
    if (!this.validateUsername(username)) {
      return;
    }

    this.basketService.signUp(username).subscribe(
      () => {
        this.loggedIn = true;
        this.currentUser = username;
        this.errorMessage = '';
        this.appComponent.updateInfo();
        this.donationAmt = '0';
        this.updateVolunteerBlocks();
        this.updateDonationAmt(username);
      },
      error => this.handleError(error, username)
    );
  }

  logOut(): void {
    this.basketService.logOut().subscribe(() => {
      this.loggedIn = false;
      this.currentUser = '';
      this.appComponent.updateInfo();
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
    let endtime = time + 1;
    let endtimeStr;
    if (endtime >= 24) {
      endtimeStr = `${endtime - 24}:00am`;
    } else if (endtime > 12) {
      endtimeStr = `${endtime - 12}:00pm`;
    } else {
      endtimeStr = `${endtime}:00am`;
    }
    return time > 12
      ? `${time - 12}:00pm - ${endtimeStr}`
      : `${time}:00am - ${endtimeStr}`;
  }

  private validateUsername(username: string): boolean {
    if (!username) {
      this.errorMessage = "Username Cannot Be Blank!";
      return false;
    }
    if (!this.isValidUsername(username)) {
      this.errorMessage = "Username can only have letters or numbers";
      return false;
    }
    if (username.length > 20) {
      this.errorMessage = "Username can only be 20 characters long";
      return false;
    }
    return true;
  }

  private updateDonationAmt(username: string): void {
    this.donationService.getUserDonationAmount(username).subscribe(
      donator => {
        this.donationAmt = donator ? parseFloat(donator.donations.toString()).toFixed(2) : '0';
      },
      () => {
        this.donationAmt = '0';
      }
    );
  }

  private updateVolunteerBlocks(): void {
    this.volunteerBlockService.getUsersBlocks().subscribe(blocks => {
      this.volunteerBlocks = blocks;
    });
  }

  private handleSuccessfulLogin(user: User): void {
    if (user) {
      this.loggedIn = true;
      this.currentUser = user.username;
      this.errorMessage = '';
      this.appComponent.updateInfo();
      this.updateDonationAmt(user.username);
      this.updateVolunteerBlocks();
    }
  }

  private handleFailedLogin(): void {
    this.loggedIn = false;
    this.currentUser = '';
    this.errorMessage = '';
    this.appComponent.updateInfo();
  }

  private handleError(error: any, username: string): void {
    this.loggedIn = false;
    this.currentUser = '';
    this.updateDonationAmt(username);
    this.appComponent.updateInfo();

    switch (error.status) {
      case 404:
        this.errorMessage = "Username Not Found!";
        break;
      case 409:
        this.errorMessage = "Username Already Exists!";
        break;
      case 500:
        this.errorMessage = "Internal Server Error, Please try again later!";
        break;
      case 0:
        this.errorMessage = "Connection Refused. Please Check Your Network!";
        break;
      default:
        this.errorMessage = "An error has occurred";
    }
  }
}