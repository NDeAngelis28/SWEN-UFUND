import { Component } from '@angular/core';
import { User } from './user';
import { BasketService } from './basket.service';



@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'Snack \'n Nap';
  current_user = '';

  constructor(private basketService: BasketService) { }
  ngOnInit(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
        if (user) {
          this.current_user = user.username;
        }
      },
      error => {
        console.error('Failed to fetch user:', error);
      }
    );
  }
}
