import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, Subject, of } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { VolunteerBlock } from './volunteer-block';

@Injectable({
  providedIn: 'root'
})
export class VolunteerService {
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  private volunteerURL = 'http://localhost:8080/volunteer';

  constructor(private http: HttpClient) { }

  getUsersBlocks(username: string): Observable<VolunteerBlock[]> {
    const url = `${this.volunteerURL}/${username}`;

    return this.http
      .get<VolunteerBlock[]>(url, this.httpOptions)
      .pipe(catchError(this.handleError<VolunteerBlock[]>('Get User Blocks')));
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
