import {Injectable } from '@angular/core';
import {HttpClient, HttpHeaders } from '@angular/common/http';
import {Observable, of } from 'rxjs';
import {catchError, tap } from 'rxjs/operators';

import { VolunteerBlock } from './volunteerBlock';

@Injectable({
    providedIn: 'root',
})

export class VolunteerBlockService {
    private volunteerBlockUrl = 'http://localhost:4200/volunteer';

    httpOptions = {
        headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
    };

    constructor(private http: HttpClient) {}
    
    getVolunteerTimes(): Observable<VolunteerBlock[]> {
        return this.http.get<VolunteerBlock[]>(this.volunteerBlockUrl)
            .pipe(catchError(this.handleError<VolunteerBlock[]>('getVolunteerTimes', [])));
    }

    private handleError<T>(operation = 'operation', result?: T) {
        return (error: any): Observable<T> => {
            console.error(error);
            return of(result as T);
        };
    }
}