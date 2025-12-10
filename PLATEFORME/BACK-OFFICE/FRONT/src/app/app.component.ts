import { Component, OnInit } from '@angular/core';
import { PrimeNGConfig } from 'primeng/api';
import { Title } from '@angular/platform-browser';
import { Router, NavigationEnd } from '@angular/router';
import { filter } from 'rxjs/operators';
import { AuthService } from './services/auth.service';
import { BundleService } from './services/bundle.service';

@Component({
    selector: 'app-root',
    templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
    isAuthenticated = false;
    bundle: any = {};

    constructor(
        private primengConfig: PrimeNGConfig,
        private titleService: Title,
        private router: Router,
        private authService: AuthService,
        private bundleService: BundleService
    ) { }

    ngOnInit() {
        this.bundle = this.bundleService.getAll();

        // Subscribe to authentication state
        this.authService.isAuthenticated$.subscribe(
            isAuth => this.isAuthenticated = isAuth
        );

        this.primengConfig.ripple = true;

        this.primengConfig.setTranslation({
            firstDayOfWeek: 6,
            dayNames: ['الأحد', 'الإثنين', 'الثلاثاء', 'الأربعاء', 'الخميس', 'الجمعة', 'السبت'],
            dayNamesShort: ['أحد', 'إثنين', 'ثلاثاء', 'أربعاء', 'خميس', 'جمعة', 'سبت'],
            dayNamesMin: ['ح', 'ن', 'ث', 'ر', 'خ', 'ج', 'س'],
            monthNames: ['جانفي', 'فيفري', 'مارس', 'أفريل', 'ماي', 'جوان', 'جويلية', 'أوت', 'سبتمبر', 'أكتوبر', 'نوفمبر', 'ديسمبر'],
            monthNamesShort: ['جانفي', 'فيفري', 'مارس', 'أفريل', 'ماي', 'جوان', 'جويلية', 'أوت', 'سبتمبر', 'أكتوبر', 'نوفمبر', 'ديسمبر'],
            today: 'اليوم',
            clear: 'مسح'
        });

        // Change page title based on route
        this.router.events.pipe(
            filter(event => event instanceof NavigationEnd)
        ).subscribe(() => {
            const url = this.router.url;
            if (url === '/' || url === '') {
                this.titleService.setTitle('المناظرات المبرمجة');
            } else {
                this.titleService.setTitle('إدراج المعلومات الخاصة بطلب ترشح');
            }
        });

        // Set initial title
        const url = this.router.url;
        if (url === '/' || url === '') {
            this.titleService.setTitle('المناظرات المبرمجة');
        }
    }

    logout(): void {
        this.authService.logout();
        this.router.navigate(['/']);
    }
}
