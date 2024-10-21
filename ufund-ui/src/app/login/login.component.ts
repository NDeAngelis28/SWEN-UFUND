import { Component } from '@angular/core';
import { BasketService } from '../basket.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  loggedIn: boolean = false;

  constructor(private basketService: BasketService) {}

  logIn(username : string) {
    this.basketService.logIn(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
      },
      error => {
        // Set loggedIn to false for any 400 or 500 level errors
        if (error.status >= 400) {
          this.loggedIn = false;
        };
      })
  }

  signUp(username : string) {
    if (username == "" || username == undefined) {
      return;
    }
    this.basketService.signUp(username).subscribe(
      response => {
        // Set loggedIn to true for successful responses
        this.loggedIn = true;
      },
      error => {
        // Set loggedIn to false for any 400 or 500 level errors
        if (error.status >= 400) {
          this.loggedIn = false;
        };
      });
  }

  logOut() {
    this.basketService.logOut().subscribe();
    this.loggedIn = false;
  }
}
