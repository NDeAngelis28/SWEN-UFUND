import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, of } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';

import { Need } from './need';

@Injectable({
  providedIn: 'root',
})
export class NeedService {
  private cupboardUrl = 'http://localhost:8080/cupboard';
  private basketUrl = 'http://localhost:8080/basket';

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };

  constructor(private http: HttpClient) {}

  /** GET cupboard from the server */
  getCupboard(): Observable<Need[]> {
    return this.http
      .get<Need[]>(this.cupboardUrl)
      .pipe(catchError(this.handleError<Need[]>('getCupboard', [])));
  }

  /** GET need by name. Will 404 if name not found */
  getNeed(name: string): Observable<Need> {
    const url = `${this.cupboardUrl}/need/${name}`;
    return this.http
      .get<Need>(url)
      .pipe(catchError(this.handleError<Need>(`getNeed name=${name}`)));
  }

  /* GET cupboard whose name contains search term */
  searchCupboard(term: string): Observable<Need[]> {
    if (!term.trim()) {
      // if not search term, return empty need array.
      return of([]);
    }
    return this.http.get<Need[]>(`${this.cupboardUrl}/?name=${term}`).pipe(
      tap((x) => x.length),
      catchError(this.handleError<Need[]>('searchCupboard', []))
    );
  }

  //////// Save methods //////////

  /** POST: add a new need to the server */
  addNeed(need: Need): Observable<Need> {
    const url = `${this.cupboardUrl}/need`;
    return this.http
      .post<Need>(url, need, this.httpOptions)
      .pipe(catchError(this.handleError<Need>('addNeed')));
  }

  /** DELETE: delete the need from the server */
  deleteNeed(name: string): Observable<Need> {
    const url = `${this.cupboardUrl}/need/${name}`;

    return this.http
      .delete<Need>(url, this.httpOptions)
      .pipe(catchError(this.handleError<Need>('deleteNeed')));
  }

  /** PUT: update the need on the server */
  updateNeed(need: Need): Observable<any> {
    const url = `${this.cupboardUrl}/need`;
    return this.http
      .put(url, need, this.httpOptions)
      .pipe(catchError(this.handleError<any>('updateNeed')));
  }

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
