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

  constructor(private appComponent: AppComponent,
    private basketService: BasketService, private volunteerBlockService: VolunteerService, private donationService: DonationService) { }

  ngOnInit(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user) { // if user retrieved
          this.loggedIn = true;
          this.currentUser = user.username;
          this.updateDonationAmt(user.username);
          this.appComponent.updateInfo();
          this.volunteerBlockService.getUsersBlocks().subscribe((blocks) => { this.volunteerBlocks = blocks;});
        }
      },
      error => {
        this.loggedIn = false;
        this.currentUser = '';
        this.appComponent.updateInfo();
      }
    );
  }
  isValidUsername(username: string): boolean{
    const regex = /^[A-Za-z0-9]/
    return regex.test(username);
  }

  logIn(username : string) {
    this.basketService.logIn(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
        this.currentUser = username;
        this.errorMessage = "";
        this.appComponent.updateInfo();
        this.updateDonationAmt(username);
        this.volunteerBlockService.getUsersBlocks().subscribe((blocks) => { this.volunteerBlocks = blocks;});
      },
      error => {
        // Set loggedIn to false for any 400 or 500 level errors
          this.loggedIn = false;
          switch (error.status) {
            case 404: { this.errorMessage = "Username Not Found!"; break; }
            case 409: { this.errorMessage = "Username Already Exists!"; break; }
            case 500: { this.errorMessage = "Internal Server Error, Please try again later!"; break; }
            case 0: {this.errorMessage = 'Connection Refused. Please Check Your Network!'; break; }
            default: { this.errorMessage = "An error has occurred"; break; }
          };
          this.currentUser = '';
          this.updateDonationAmt(username);
          this.appComponent.updateInfo();
      })
  }

  signUp(username : string) {
    if (username == "" || username == undefined) {
      this.errorMessage = "Username Cannot Be Blank!";
      return;
    }

    if(!(this.isValidUsername(username))){
      this.errorMessage = "Username can only have letters or numbers";
      console.log("Failed to add user, username has special character");
      return;
    }
    if(username.length > 20){
      this.errorMessage = "Username can only be 20 characters long";
      console.log("Failed to add user, username is too long");
      return;
    }
    
    this.basketService.signUp(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
        this.currentUser = username;
        this.errorMessage = '';
        this.appComponent.updateInfo();
        this.donationAmt = '0';
        this.volunteerBlockService.getUsersBlocks().subscribe((blocks) => { this.volunteerBlocks = blocks; });
        this.updateDonationAmt(username);
      },
      error => {
        // Set loggedIn to false for any 400 or 500 level errors
          this.loggedIn = false;
          switch (error.status) {
            case 404: { this.errorMessage = "Username Not Found!"; break; }
            case 409: { this.errorMessage = "Username Already Exists!"; break; }
            case 500: { this.errorMessage = "Internal Server Error, Please try again later!"; break; }
            case 0: {this.errorMessage = 'Connection Refused. Please Check Your Network!'; break; }
            default: { this.errorMessage = "An error has occurred"; break; }
          };
          this.currentUser = '';
          this.volunteerBlocks = [];
          this.appComponent.updateInfo();
          this.updateDonationAmt(username);
      });
  }

  updateDonationAmt(username: string) {
    this.donationService.getUserDonationAmount(username).subscribe(
      (donator) => {
        if (donator == null) {
          this.donationAmt = '0';
          return;
        }
        var str = donator.donations.toString();
        this.donationAmt = parseFloat(str).toFixed(2);
      },
      (error) => {
        this.donationAmt = '0';
      });
  }

  logOut() {
    this.basketService.logOut().subscribe((result) => {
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
}
