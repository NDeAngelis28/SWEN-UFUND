import { Injectable } from '@angular/core';

@Injectable({
    providedIn: 'root',
  })
  export class CupboardComponent{
    showAddNeed = false;
    showAddNeedModal(){
        this.showAddNeed = true;

    }
    hideAddNeedModal(){
        this.showAddNeed = false;

    }
  }



