import {Injectable } from '@angular/core';
import {HttpClient, HttpHeaders } from '@angular/common/http';
import {Observable, of } from 'rxjs';
import {catchError, tap } from 'rxjs/operators';

import { VolunteerBlock } from './volunteerBlock';

@Injectable({
    providedIn: 'root',
})

export class VolunteerBlockService {
    private volunteerBlockUrl = 'http://localhost:8080/volunteer';

    httpOptions = {
        headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
    };

    constructor(private http: HttpClient) {}
    
    getVolunteerTimes(): Observable<VolunteerBlock[]> {
        console.log(`Requesting: ${this.volunteerBlockUrl}`);
        return this.http.get<VolunteerBlock[]>(`${this.volunteerBlockUrl}/blocks`)
            .pipe(
                tap(data => console.log('Data:', data)),
                catchError(this.handleError<VolunteerBlock[]>('getVolunteerTimes', []))
            );
    }

    addVolunteerBlock(volunteerBlock: VolunteerBlock): Observable<VolunteerBlock> {
        const url = `${this.volunteerBlockUrl}/add`;
        return this.http.post<VolunteerBlock>(url, volunteerBlock, this.httpOptions)
            .pipe(catchError(this.handleError<VolunteerBlock>('addVolunteerBlock')));
    }

    private handleError<T>(operation = 'operation', result?: T) {
        return (error: any): Observable<T> => {
            console.error(error);
            return of(result as T);
        };
    }
}