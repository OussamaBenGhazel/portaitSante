import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { AuthService } from '../../services/auth.service';
import { BundleService } from '../../services/bundle.service';
import { MessageService } from 'primeng/api';
import { environment } from '../../../environments/environment';

@Component({
    selector: 'app-auth-dialog',
    templateUrl: './auth-dialog.component.html',
    styleUrls: ['./auth-dialog.component.scss']
})
export class AuthDialogComponent {
    @Input() visible: boolean = false;
    @Input() numAvis: string = '';
    @Output() visibleChange = new EventEmitter<boolean>();
    @Output() authSuccess = new EventEmitter<string>();

    authForm: FormGroup;
    bundle: any = {};
    loading = false;

    constructor(
        private fb: FormBuilder,
        private authService: AuthService,
        private bundleService: BundleService,
        private messageService: MessageService,
        private http: HttpClient
    ) {
        this.bundle = this.bundleService.getAll();

        this.authForm = this.fb.group({
            numId: ['', [Validators.required, Validators.pattern(/^\d{8}$/)]],
            mdp: ['', [Validators.required, Validators.minLength(8)]]
        });
    }

    onSubmit(): void {
        if (this.authForm.invalid) {
            this.authForm.markAllAsTouched();
            return;
        }

        this.loading = true;
        const request = this.authForm.value;

        this.authService.login(request).subscribe({
            next: (response) => {


                if (this.numAvis) {
                    this.http.post<boolean>(
                        `${environment.baseApi}/condidature/check-registration`,
                        { nationalId: response.numId, numAvis: this.numAvis }
                    ).subscribe({
                        next: (exists) => {

                            this.loading = false;
                            if (exists) {
                                this.authService.logout();
                                this.messageService.add({
                                    severity: 'warn',
                                    summary: this.bundle.warningTitle || 'تنبيه',
                                    detail: this.bundle['auth.alreadyRegistered'] || 'لقد قمت بالتسجيل في هذه المناظرة من قبل'
                                });
                                this.closeDialog();
                            } else {

                                this.messageService.add({
                                    severity: 'success',
                                    summary: this.bundle['auth.loginSuccess'] || 'تم تسجيل الدخول بنجاح',
                                    detail: ''
                                });
                                this.authSuccess.emit(response.numId);
                                this.closeDialog();
                            }
                        },
                        error: () => {
                            this.loading = false;
                            this.messageService.add({
                                severity: 'success',
                                summary: this.bundle['auth.loginSuccess'] || 'تم تسجيل الدخول بنجاح',
                                detail: ''
                            });
                            this.authSuccess.emit(response.numId);
                            this.closeDialog();
                        }
                    });
                } else {

                    this.loading = false;
                    this.messageService.add({
                        severity: 'success',
                        summary: this.bundle['auth.loginSuccess'] || 'تم تسجيل الدخول بنجاح',
                        detail: ''
                    });
                    this.authSuccess.emit(response.numId);
                    this.closeDialog();
                }
            },
            error: (error) => {
                this.loading = false;

                const errorMessage = error.error?.message === 'Invalid credentials'
                    ? this.bundle['auth.invalidCredentials'] || 'كلمة السر غير صحيحة'
                    : this.bundle['auth.authenticationFailed'] || 'فشل تسجيل الدخول، يرجى المحاولة مرة أخرى';

                this.messageService.add({
                    severity: 'error',
                    summary: this.bundle.errorTitle || 'خطأ',
                    detail: errorMessage
                });
            }
        });
    }

    closeDialog(): void {
        this.visible = false;
        this.visibleChange.emit(false);
        this.authForm.reset();
    }

    getErrorMessage(fieldName: string): string {
        const control = this.authForm.get(fieldName);
        if (!control || !control.errors || !control.touched) {
            return '';
        }

        if (control.errors['required']) {
            return fieldName === 'numId'
                ? this.bundle['auth.nationalIdRequired'] || 'ب.ت.و مطلوب'
                : this.bundle['auth.passwordRequired'] || 'كلمة السر مطلوبة';
        }

        if (control.errors['pattern']) {
            return this.bundle['auth.nationalId8Digits'] || 'ب.ت.و يجب أن يكون 8 أرقام';
        }

        if (control.errors['minlength']) {
            return this.bundle['auth.passwordMinLength'] || 'كلمة السر يجب أن تتكون من 8 أحرف على الأقل';
        }

        return '';
    }
}
