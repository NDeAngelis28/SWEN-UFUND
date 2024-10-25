import { Component } from '@angular/core';
import { BasketService } from '../basket.service';
import { User } from '../user';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css',
})
export class DashboardComponent {
  logInText: string = '';

  constructor(private basketService: BasketService) {}

  ngOnInit(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user) {
          // if user retrieved
          this.logInText = 'Log Out Here';
        }
      },
      (error) => {
        console.error('Failed to fetch user:', error);
        this.logInText = 'Log In Or Sign Up!';
      }
    );
  }
}
