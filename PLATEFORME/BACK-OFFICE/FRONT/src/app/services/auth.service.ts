import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable } from 'rxjs';
import { tap } from 'rxjs/operators';
import { environment } from '../../environments/environment';

export interface AuthRequest {
    numId: string;
    mdp: string;
}

export interface AuthResponse {
    token: string;
    numId: string;
}

@Injectable({
    providedIn: 'root'
})
export class AuthService {
    private numIdKey = 'auth_numId';
    private isAuthenticatedSubject = new BehaviorSubject<boolean>(this.hasNumId());
    public isAuthenticated$ = this.isAuthenticatedSubject.asObservable();

    constructor(private http: HttpClient) { }

    login(request: AuthRequest): Observable<AuthResponse> {
        return this.http.post<AuthResponse>(`${environment.baseApi}/auth/login`, request)
            .pipe(
                tap(response => {
                    // Only store numId in sessionStorage (not localStorage)
                    // Token is stored in database
                    sessionStorage.setItem(this.numIdKey, response.numId);
                    this.isAuthenticatedSubject.next(true);
                })
            );
    }

    logout(): void {
        const numId = this.getNumId();
        if (numId) {
            // Call backend to clear token from database
            this.http.post(`${environment.baseApi}/auth/logout?numId=${numId}`, {}).subscribe();
        }
        sessionStorage.clear();
        this.isAuthenticatedSubject.next(false);
    }

    getNumId(): string | null {
        return sessionStorage.getItem(this.numIdKey);
    }

    isAuthenticated(): boolean {
        return this.hasNumId();
    }

    private hasNumId(): boolean {
        return !!this.getNumId();
    }
}
