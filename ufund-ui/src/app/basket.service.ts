import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpResponse } from '@angular/common/http';

import { BehaviorSubject, Observable, Subject, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import { Need } from './need';
import { User } from './user';

@Injectable({
  providedIn: 'root',
})
export class BasketService {
  private notifySource = new Subject<void>();
  notify$ = this.notifySource.asObservable();
  private basketCountSource = new BehaviorSubject<number>(0);
  basketCount$ = this.basketCountSource.asObservable();

  private basketUrl = 'http://localhost:8080/basket';
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  constructor(private http: HttpClient) {}

  notifyBasket() {
    this.notifySource.next();
  }

  updateBasketCount(newCount: number): void {
    this.basketCountSource.next(newCount);
  }

  // Get the current basket count
  getCurrentBasketCount(): number {
    return this.basketCountSource.getValue();
  }

  addNeedBasket(need: Need): Observable<Need> {
    const url = `${this.basketUrl}/need`;

    return this.http
      .post<Need>(url, need, this.httpOptions)
      .pipe(catchError(this.handleError<Need>('addNeedBasket')));
  }

  logIn(username: String): Observable<User> {
    const url = `${this.basketUrl}/login/?username=${username}`;

    return this.http
      .get<User>(url, this.httpOptions)
      .pipe(catchError(this.handleError<User>('LogIn')));
  }

  checkout(): Observable<User> {
    const url = `${this.basketUrl}/checkout`;

    return this.http
      .put<User>(url, this.httpOptions)
      .pipe(catchError(this.handleError<User>('Checkout')));
  }

  getUser(): Observable<User> {
    const url = `${this.basketUrl}/user`;

    return this.http
      .get<User>(url, this.httpOptions)
      .pipe(catchError(this.handleError<User>('GetUser')));
  }

  signUp(username: String): Observable<User> {
    const url = `${this.basketUrl}/signup/?username=${username}`;

    return this.http
      .post<User>(url, this.httpOptions)
      .pipe(catchError(this.handleError<User>('SignUp')));
  }

  logOut() {
    const url = `${this.basketUrl}/logout`;

    return this.http
      .put<User>(url, this.httpOptions)
      .pipe(catchError(this.handleError<User>('LogOut')));
  }

  /** GET basket from the server */
  getBasket(): Observable<Need[]> {
    return this.http
      .get<Need[]>(this.basketUrl)
      .pipe(catchError(this.handleError<Need[]>('getBasket', [])));
  }

  removeFromBasket(name: String): Observable<Need> {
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
