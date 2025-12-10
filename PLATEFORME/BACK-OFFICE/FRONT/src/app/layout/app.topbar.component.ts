import { Component, ElementRef, ViewChild } from '@angular/core';
import { MenuItem } from 'primeng/api';
import { LayoutService } from "./service/app.layout.service";
import { BundleService } from '../services/bundle.service';
import { AuthService } from '../services/auth.service';
import { Router } from '@angular/router';

@Component({
    selector: 'app-topbar',
    templateUrl: './app.topbar.component.html'
})
export class AppTopBarComponent {

    items!: MenuItem[];
    bundle: any = {};
    isAuthenticated = false;
    userNumId: string = '';

    @ViewChild('menubutton') menuButton!: ElementRef;

    @ViewChild('topbarmenubutton') topbarMenuButton!: ElementRef;

    @ViewChild('topbarmenu') menu!: ElementRef;

    constructor(public layoutService: LayoutService, private router: Router, private bundleService: BundleService, private authService: AuthService) {
        this.bundle = this.bundleService.getAll();

        this.authService.isAuthenticated$.subscribe(
            isAuth => {
                this.isAuthenticated = isAuth;
                if (isAuth) {
                    this.userNumId = this.authService.getNumId() || '';
                } else {
                    this.userNumId = '';
                }
            }
        );
    }

    get pageTitle(): string {
        const url = this.router.url;
        if (url === '/' || url === '' || url === '/#/' || url === '/#') {
            return this.bundle.concoursPageTitle || 'المناظرات المبرمجة';
        }
        return this.bundle.formPageTitle || 'إدراج المعلومات الخاصة بطلب ترشح';
    }

    get isConcoursListPage(): boolean {
        const url = this.router.url;
        return url === '/' || url === '' || url === '/#/' || url === '/#';
    }

    logout(): void {
        localStorage.clear();
        this.authService.logout();
        this.router.navigate(['/']);
    }
}

