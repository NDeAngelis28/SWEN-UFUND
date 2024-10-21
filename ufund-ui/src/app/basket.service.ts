import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, of } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';

import { Need } from './need';

@Injectable({
  providedIn: 'root'
})
export class BasketService {
  private basketUrl = 'http://localhost:8080/basket';
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  constructor(private http: HttpClient) {}

  addNeedBasket(need: Need): Observable<Need> {
    const url = `${this.basketUrl}/need`;
    return this.http
      .post<Need>(url, need, this.httpOptions)
      .pipe(catchError(this.handleError<Need>('addNeedBasket')));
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
      console.error(error); // log to console instead

      // Let the app keep running by returning an empty result.
      return of(result as T);
    };
  }
}
