import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import { Need } from './need';
import { User } from './user';

@Injectable({
  providedIn: 'root',
})
export class BasketService {
  private basketUrl = 'http://localhost:8080/basket';
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  constructor(private http: HttpClient) {}

  addNeedBasket(need: Need): Observable<Need> {
    const url = `${this.basketUrl}/need`;
    
    return this.http.post<Need>(url, need, this.httpOptions)
      .pipe(catchError(this.handleError<Need>('addNeedBasket', undefined)));
  }

  logIn(username: String): Observable<User> {
    const url = `${this.basketUrl}/login/?username=${username}`;

    return this.http.get<User>(url, this.httpOptions)
    .pipe(catchError(this.handleError<User>('LogIn', undefined)));
  }

  getUser(): Observable<User> {
    const url = `${this.basketUrl}/user`;

    return this.http.get<User>(url, this.httpOptions)
    .pipe(catchError(this.handleError<User>('GetUser', undefined)));
  }

  signUp(username: String): Observable<User> {
    const url = `${this.basketUrl}/signup/?username=${username}`;

    return this.http.post<User>(url, this.httpOptions)
    .pipe(catchError(this.handleError<User>('SignUp', undefined)));
  }

  logOut() {
    const url = `${this.basketUrl}/logout`;

    return this.http.put<User>(url, this.httpOptions)
    .pipe(catchError(this.handleError<User>('LogOut', undefined)));
  }

  /** GET basket from the server */
  getBasket(): Observable<Need[]> {
    return this.http.get<Need[]>(this.basketUrl)
      .pipe(catchError(this.handleError<Need[]>('getBasket', [])));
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
      console.error(operation + ": " + error); // log to console instead

      // Let the app keep running by returning an empty result.
      return of(result as T);
    };
  }
}
