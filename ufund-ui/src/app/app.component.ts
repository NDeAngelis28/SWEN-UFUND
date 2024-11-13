import { Component } from '@angular/core';
import { BasketService } from './basket.service';
import { User } from './user';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent {
<<<<<<< HEAD
  title = 'Nap Snack';
=======
  title = 'Snack \'n Nap';
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
  username: String = '';
  user: User | undefined;

  constructor(private basketService: BasketService) {}

  ngOnInit(): void {
    this.updateInfo();
  }

  updateInfo(): void {
    this.basketService.getUser().subscribe(
      (user: User) => {
<<<<<<< HEAD
        if (user) {
          // if user retrieved
=======
        if (user) { // if user retrieved
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
          this.user = user;
          this.username = user.username;
        }
      },
<<<<<<< HEAD
      (error) => {
=======
      error => {
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
        this.user = undefined;
        this.username = 'Not logged in';
      }
    );
  }
}
