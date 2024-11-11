import { Component } from '@angular/core';
import { BasketService } from './basket.service';
import { User } from './user';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent {
  title = 'Nap Snack';
  current_user: String = '';

  constructor(private basketService: BasketService) {}

  ngOnInit(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user) {
          // if user retrieved
          this.current_user = user.username;
        }
      },
      (error) => {
        console.error('Failed to fetch user:', error);
        this.current_user = 'Not logged in';
      }
    );
  }
}
