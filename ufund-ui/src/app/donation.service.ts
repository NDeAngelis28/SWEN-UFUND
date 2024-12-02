import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Donator } from './donator';

@Injectable({
  providedIn: 'root',
})
export class DonationService {
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  private readonly donationURL = 'http://localhost:8080/donator';

  constructor(private readonly http: HttpClient) {}

  getUserDonationAmount(username: string): Observable<Donator> {
    const url = `${this.donationURL}/${username}`;

    return this.http
      .get<Donator>(url, this.httpOptions)
      .pipe(catchError(this.handleError<Donator>('Get User Donation Amount')));
  }

  getDonators(): Observable<Donator[]> {
    return this.http
      .get<Donator[]>(this.donationURL)
      .pipe(catchError(this.handleError<Donator[]>('getDonators', [])));
  }

  getTotalDonations(): Observable<number> {
    const url = `${this.donationURL}/total`;

    return this.http
      .get<number>(url, this.httpOptions)
      .pipe(catchError(this.handleError<number>('Total Donations')));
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
