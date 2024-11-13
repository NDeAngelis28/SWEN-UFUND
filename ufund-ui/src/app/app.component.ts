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
<<<<<<< HEAD
  title = 'Nap Snack';
=======
  title = 'Snack \'n Nap';
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
=======
  title = 'Nap Snack';
>>>>>>> 43e03ebb45fea2f80a299e317afe0f961587884d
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
<<<<<<< HEAD
        if (user) {
          // if user retrieved
=======
        if (user) { // if user retrieved
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
=======
        if (user) {
          // if user retrieved
>>>>>>> 43e03ebb45fea2f80a299e317afe0f961587884d
          this.user = user;
          this.username = user.username;
        }
      },
<<<<<<< HEAD
<<<<<<< HEAD
      (error) => {
=======
      error => {
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
=======
      (error) => {
>>>>>>> 43e03ebb45fea2f80a299e317afe0f961587884d
        this.user = undefined;
        this.username = 'Not logged in';
      }
    );
  }
}
