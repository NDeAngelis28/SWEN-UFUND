import { Component } from '@angular/core';
import { BasketService } from '../basket.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  constructor(private basketService: BasketService) {}

  logIn(username : string) {
    this.basketService.logIn(username).subscribe();
  }

  signUp(username : string) {
    this.basketService.signUp(username).subscribe();
  }
}
