import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpRequest, HttpHandler, HttpEvent, HttpErrorResponse, HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, switchMap } from 'rxjs/operators';
import { AuthService } from '../services/auth.service';
import { BundleService } from '../services/bundle.service';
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
        private bundleService: BundleService,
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
                    this.handleError(error);
                    return throwError(() => error);
                })
            );
        }

        return next.handle(request).pipe(
            catchError((error: HttpErrorResponse) => {
                this.handleError(error);
                return throwError(() => error);
            })
        );
    }

    private handleError(error: HttpErrorResponse): void {
        const bundle = this.bundleService.getAll();

        // Don't show toast for specific endpoints that handle their own errors
        if (error.url?.includes('/check/')) {
            return;
        }

        let severity: 'error' | 'warn' | 'info' = 'error';
        let summary = bundle.errorTitle || 'خطأ';
        let detail = '';

        switch (error.status) {
            case 400:
                detail = bundle['error.400'] || 'طلب غير صالح';
                break;
            case 401:
                detail = bundle['error.401'] || 'غير مصرح';
                severity = 'warn';
                break;
            case 403:
                detail = bundle['error.403'] || 'ليس لديك صلاحية';
                break;
            case 404:
                detail = bundle['error.404'] || 'المورد غير موجود';
                break;
            case 409:
                detail = bundle['error.409'] || 'تعارض في البيانات';
                break;
            case 413:
                detail = bundle['error.413'] || 'حجم الملف كبير';
                break;
            case 415:
                detail = bundle['error.415'] || bundle.invalidFileType || 'نوع الملف غير مدعوم';
                break;
            case 500:
                detail = bundle['error.500'] || 'خطأ في الخادم';
                break;
            case 502:
                detail = bundle['error.502'] || 'خطأ في الاتصال';
                break;
            case 503:
                detail = bundle['error.503'] || 'الخدمة غير متاحة';
                break;
            case 504:
                detail = bundle['error.504'] || 'انتهت مهلة الاتصال';
                break;
            default:
                if (error.status === 0) {
                    detail = bundle['error.network'] || 'فشل الاتصال';
                } else {
                    detail = bundle['error.unknown'] ? `${bundle['error.unknown']} (${error.status})` : `خطأ (${error.status})`;
                }
        }

        this.messageService.add({
            severity: severity,
            summary: summary,
            detail: detail
        });
    }
}
