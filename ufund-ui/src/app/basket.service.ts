import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, Subject, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import { Need } from './need';
import { User } from './user';

@Injectable({
  providedIn: 'root',
})
export class BasketService {
  private readonly notifySource = new Subject<void>();
  private readonly notifyCheckoutSource = new Subject<void>();  
  notify$ = this.notifySource.asObservable();
  notifyCheckout$ = this.notifyCheckoutSource.asObservable();

  private readonly basketUrl = 'http://localhost:8080/basket';
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  constructor(private readonly http: HttpClient) {}

  notifyBasket() {
    this.notifySource.next();
  }

  notifyCheckout() {
    this.notifyCheckoutSource.next();
  }

  addNeedBasket(need: Need): Observable<Need> {
    const url = `${this.basketUrl}/need`;
    const failedNeed: Need = {
      name: 'Failed',
      cost: 0,
      quantity: 0,
      type: 'Failed',
      description: 'Failed'
    };
    return this.http
      .post<Need>(url, need, this.httpOptions)
      .pipe(catchError(this.handleError<Need>('addNeedBasket', failedNeed)));
  }

  editBasketNeed(need: Need): Observable<User> {
    const url = `${this.basketUrl}/edit`;

    return this.http.put<User>(url, need, this.httpOptions)
    .pipe(catchError(this.handleError<User>('editBasketNeed')));
  }

  logIn(username: string): Observable<User> {
    const url = `${this.basketUrl}/login/?username=${username}`;

    return this.http.get<User>(url, this.httpOptions);
  }

  checkout(): Observable<User> {
    const url = `${this.basketUrl}/checkout`;

    return this.http
      .put<User>(url, this.httpOptions)
      .pipe(catchError(this.handleError<User>('Checkout')));
  }

  getUser(): Observable<User> {
    const url = `${this.basketUrl}/user`;

    return this.http.get<User>(url, this.httpOptions);
  }

  signUp(username: string): Observable<User> {
    const url = `${this.basketUrl}/signup/?username=${username}`;

    return this.http.post<User>(url, this.httpOptions);
  }

  logOut() {
    const url = `${this.basketUrl}/logout`;

    return this.http.put<User>(url, this.httpOptions);
  }

  /** GET basket from the server */
  getBasket(): Observable<Need[]> {
    return this.http
      .get<Need[]>(this.basketUrl)
      .pipe(catchError(this.handleError<Need[]>('getBasket', [])));
  }

  removeFromBasket(name: string): Observable<Need> {
    const url = `${this.basketUrl}/need/${name}`;

    return this.http
      .delete<Need>(url, this.httpOptions)
      .pipe(catchError(this.handleError<Need>('deleteNeed')));
  }

  /**
   * Handle Http operation that failed.
   * Let the app continue.
   *
   * @param operation - name of the operation that failed
   * @param result - optional value to return as the observable result
   */
  private handleError<T>(operation = 'operation', result?: T) {
    return (error: any): Observable<T> => {
      console.error(operation + ': ' + error); // log to console instead

      // Let the app keep running by returning an empty result.
      return of(result as T);
    };
  }
}
