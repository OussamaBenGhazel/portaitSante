import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { environment } from '../../../environments/environment';

export interface LineAvis {
    numAvis: string;
    ordreAvis: number;
    filiaire: string;
    rang: string;
    annee: number;
    dateDebut?: string;
    dateCloture?: string;
}

@Injectable({
    providedIn: 'root'
})
export class ConcoursService {

    constructor(private http: HttpClient) { }

    getAll(): Observable<LineAvis[]> {
        return this.http.get<any>(`${environment.baseApi}/line-avis`).pipe(
            map(response => response.data || [])
        );
    }
}
