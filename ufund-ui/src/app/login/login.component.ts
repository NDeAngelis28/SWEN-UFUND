import { Component } from '@angular/core';
import { BasketService } from '../basket.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  loggedIn: boolean = false;
  errorMessage: string = "";

  constructor(private basketService: BasketService) {}

  logIn(username : string) {
    this.basketService.logIn(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
        this.errorMessage = "";
      },
      error => {
        // Set loggedIn to false for any 400 or 500 level errors
        if (error.status >= 400) {
          this.loggedIn = false;
          switch (error.status) {
            case 404: { this.errorMessage = "Username Not Found!"; break; }
            case 409: { this.errorMessage = "Username Already Exists!"; break; }
            case 500: { this.errorMessage = "Internal Server Error, Please try again later!"; break; }
          }
        };
      })
  }

  signUp(username : string) {
    if (username == "" || username == undefined) {
      this.errorMessage = "Username cannot be blank!";
      return;
    }
    this.basketService.signUp(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
        this.errorMessage = "";
      },
      error => {
        // Set loggedIn to false for any 400 or 500 level errors
        if (error.status >= 400) {
          this.loggedIn = false;
          switch (error.status) {
            case 404: { this.errorMessage = "Username Not Found!"; break; }
            case 409: { this.errorMessage = "Username Already Exists!"; break; }
            case 500: { this.errorMessage = "Internal Server Error, Please try again later!"; break; }

          }
        };
      });
  }

  logOut() {
    this.basketService.logOut().subscribe();
    this.loggedIn = false;
  }
}
