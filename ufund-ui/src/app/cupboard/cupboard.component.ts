import { Component } from '@angular/core';
import { Need } from '../need';

@Component({
  selector: 'app-cupboard',
  templateUrl: './cupboard.component.html',
  styleUrl: './cupboard.component.css'
})
export class CupboardComponent {
  need: Need = {
    name: 'Cookie',
    cost: 10.25,
    quantity: 2,
    type: 'food',
    description: 'chili powder cookies mmmmm'
  };

}
