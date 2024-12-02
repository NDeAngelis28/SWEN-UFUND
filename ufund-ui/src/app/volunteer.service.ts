import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { VolunteerBlock } from './volunteer-block';

@Injectable({
  providedIn: 'root'
})
export class VolunteerService {
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  private readonly volunteerURL = 'http://localhost:8080/volunteer';

  constructor(private readonly http: HttpClient) { }

  getUsersBlocks(): Observable<VolunteerBlock[]> {
    const url = `${this.volunteerURL}`;

    return this.http
      .get<VolunteerBlock[]>(url, this.httpOptions)
      .pipe(catchError(this.handleError<VolunteerBlock[]>('Get User Blocks')));
  }

  getAllBlocks(): Observable<VolunteerBlock[]> {
    const url = `${this.volunteerURL}/blocks`;

    return this.http
      .get<VolunteerBlock[]>(url, this.httpOptions)
      .pipe(catchError(this.handleError<VolunteerBlock[]>('Get All Blocks')));
  }

  delete(date: number, time: number){
    let id = date * 100 + time;
    const url = `${this.volunteerURL}/${id}`;

    return this.http.delete<VolunteerBlock>(url, this.httpOptions)
      .pipe(catchError(this.handleError<VolunteerBlock>('delete block')));
  }

  editBlock(block: VolunteerBlock){
    const url = `${this.volunteerURL}/block`;

    return this.http.put<VolunteerBlock>(url, block, this.httpOptions)
      .pipe(catchError(this.handleError<VolunteerBlock>('update block')));
  }

  add(block:VolunteerBlock){
    const url = `${this.volunteerURL}/block`;

    return this.http.post<VolunteerBlock>(url, block, this.httpOptions)
      .pipe(catchError(this.handleError<VolunteerBlock>('add block')));
  }

  signUp(block:VolunteerBlock){
    const url = `${this.volunteerURL}/block/${block.date*100+block.startTime}`;

    return this.http.post<VolunteerBlock>(url, this.httpOptions)
      .pipe(catchError(this.handleError<VolunteerBlock>('sign up block')));
  }

  removeSignUp(timekey: number) {
    const url = `${this.volunteerURL}/block/${timekey}`;

    return this.http.delete<VolunteerBlock>(url, this.httpOptions)
    .pipe(catchError(this.handleError<VolunteerBlock>('remove sign up block')));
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
