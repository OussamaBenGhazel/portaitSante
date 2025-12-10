import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpRequest, HttpHandler, HttpEvent, HttpErrorResponse, HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, switchMap } from 'rxjs/operators';
import { AuthService } from '../services/auth.service';
import { MessageService } from 'primeng/api';
import { environment } from '../../environments/environment';

interface TokenInfo {
    token: string | null;
    tokenExpiration: string | null;
    valid: boolean;
}

@Injectable()
export class JwtInterceptor implements HttpInterceptor {

    constructor(
        private authService: AuthService,
        private messageService: MessageService,
        private http: HttpClient
    ) { }

    intercept(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {

        // Skip interceptor for auth endpoints and token-info endpoint
        if (request.url.includes('/auth/')) {
            return next.handle(request);
        }

        const numId = this.authService.getNumId();

        if (numId) {

            return this.http.get<TokenInfo>(`${environment.baseApi}/auth/token-info?numId=${numId}`).pipe(
                switchMap(tokenInfo => {
                    if (tokenInfo.valid && tokenInfo.token) {

                        request = request.clone({
                            setHeaders: {
                                Authorization: `Bearer ${tokenInfo.token}`
                            }
                        });
                    }
                    return next.handle(request);
                }),
                catchError((error: HttpErrorResponse) => {
                    if (error.status === 403) {
                        this.messageService.add({
                            severity: 'error',
                            summary: 'خطأ',
                            detail: 'ليس لديك صلاحية للوصول إلى هذا المورد'
                        });
                    } else if (error.status === 500) {
                        this.messageService.add({
                            severity: 'error',
                            summary: 'خطأ في الخادم',
                            detail: 'حدث خطأ في الخادم، يرجى المحاولة لاحقًا'
                        });
                    }

                    return throwError(() => error);
                })
            );
        }

        return next.handle(request).pipe(
            catchError((error: HttpErrorResponse) => {
                if (error.status === 403) {
                    this.messageService.add({
                        severity: 'error',
                        summary: 'خطأ',
                        detail: 'ليس لديك صلاحية للوصول إلى هذا المورد'
                    });
                } else if (error.status === 500) {
                    this.messageService.add({
                        severity: 'error',
                        summary: 'خطأ في الخادم',
                        detail: 'حدث خطأ في الخادم، يرجى المحاولة لاحقًا'
                    });
                }

                return throwError(() => error);
            })
        );
    }
}
