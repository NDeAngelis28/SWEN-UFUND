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
  username: string = '';
  user: User | undefined;

  constructor(private readonly basketService: BasketService) {}

  ngOnInit(): void {
    this.updateInfo();
  }

  updateInfo(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user) {
          // if user retrieved
          this.user = user;
          this.username = user.username;
        }
      },
      (error) => {
        this.user = undefined;
        this.username = 'Not logged in';
      }
    );
  }
}
