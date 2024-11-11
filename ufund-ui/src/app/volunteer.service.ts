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
        return this.http.get<VolunteerBlock[]>(this.volunteerBlockUrl)
            .pipe(catchError(this.handleError<VolunteerBlock[]>('getVolunteerTimes', [])));
    }

    getVolunteerTime(id: number): Observable<VolunteerBlock> {
        const url = `${this.volunteerBlockUrl}/${id}`;
        return this.http.get<VolunteerBlock>(url)
            .pipe(catchError(this.handleError<VolunteerBlock>(`getVolunteerTime id=${id}`, undefined)));
    }

    searchVolunteerTimes(term: string): Observable<VolunteerBlock[]> {
        if (!term.trim()) {
            return of([]);
        }
        return this.http.get<VolunteerBlock[]>(`${this.volunteerBlockUrl}/?name=${term}`).pipe(
            tap((x) => x.length),
            catchError(this.handleError<VolunteerBlock[]>('searchVolunteerTimes', []))
        );
    }

    addVolunteerTime(volunteerBlock: VolunteerBlock): Observable<VolunteerBlock> {
        const url = `${this.volunteerBlockUrl}/volunteer`;
        return this.http.post<VolunteerBlock>(url, volunteerBlock, this.httpOptions)
            .pipe(catchError(this.handleError<VolunteerBlock>('addVolunteerTime')));
    }

    deleteVolunteerTime(id: number): Observable<VolunteerBlock> {
        const url = `${this.volunteerBlockUrl}/${id}`;
        return this.http.delete<VolunteerBlock>(url, this.httpOptions)
            .pipe(catchError(this.handleError<VolunteerBlock>('deleteVolunteerTime')));
    }

    private handleError<T>(operation = 'operation', result?: T) {
        return (error: any): Observable<T> => {
            console.error(error);
            return of(result as T);
        };
    }
}