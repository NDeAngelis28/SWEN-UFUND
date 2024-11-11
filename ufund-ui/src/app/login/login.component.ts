import { Component } from '@angular/core';
import { BasketService } from '../basket.service';
import { User } from '../user';
import { AppComponent } from '../app.component';
import { VolunteerBlock } from '../volunteer-block';
import { VolunteerService } from '../volunteer.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  loggedIn: boolean = false;
  errorMessage: string = "";
  donationAmt: number = 0;
  volunteerBlocks: VolunteerBlock[] = [];

  constructor(private appComponent: AppComponent,
    private basketService: BasketService, private volunteerService: VolunteerService) { }

  ngOnInit(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user) { // if user retrieved
          this.loggedIn = true;
          this.updateDonationAmt(user.username);
          this.volunteerService.getUsersBlocks(user.username).subscribe((blocks) => { this.volunteerBlocks = blocks;});
        }
      },
      error => {
        console.error('Failed to fetch user:', error);
        this.loggedIn = false;
        this.appComponent.current_user = "Not logged in";
      }
    );
  }
  
  logIn(username : string) {
    this.basketService.logIn(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
        this.errorMessage = "";
        this.appComponent.current_user = username;
        this.updateDonationAmt(username);
        this.volunteerService.getUsersBlocks(username).subscribe((blocks) => { this.volunteerBlocks = blocks;});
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
      })
  }

  signUp(username : string) {
    if (username == "" || username == undefined) {
      this.errorMessage = "Username Cannot Be Blank!";
      return;
    }
    this.basketService.signUp(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
        this.errorMessage = "";
        this.appComponent.current_user = username;
        this.donationAmt = 0;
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
      });
  }

  updateDonationAmt(username: String) {
    // this.donationService.getDonator(username).subscribe(
    //   (donator) => {this.donationAmt = donator.donations;}
    // )
  }

  logOut() {
    this.basketService.logOut().subscribe(() => {    this.loggedIn = false;    });
    this.appComponent.current_user = "Not logged in";
  }
}
