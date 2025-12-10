import { OnInit } from '@angular/core';
import { Component } from '@angular/core';
import { Router, NavigationEnd } from '@angular/router';
import { filter } from 'rxjs/operators';
import { LayoutService } from './service/app.layout.service';
import { BundleService } from '../services/bundle.service';

@Component({
    selector: 'app-menu',
    templateUrl: './app.menu.component.html'
})
export class AppMenuComponent implements OnInit {

    model: any[] = [];
    bundle: any = {};

    constructor(public layoutService: LayoutService, private router: Router, private bundleService: BundleService) {
        this.bundle = this.bundleService.getAll();
    }

    ngOnInit() {
        this.buildModel();
        this.router.events.pipe(filter(e => e instanceof NavigationEnd)).subscribe(() => {
            this.buildModel();
        });
    }

    private buildModel() {
        const formCompleted = !!localStorage.getItem('requestForm') || this.router.url.includes('/request/certificates');
        const certEnabled = localStorage.getItem('certificatesVisible') === 'true' || this.router.url.includes('/request/certificates');
        const docsEnabled = localStorage.getItem('documentsVisible') === 'true' || this.router.url.includes('/request/documents');
        this.model = [
            {
                label: (this.bundle as any).menu?.formSection || 'الاستمارة',
                items: [
                    { label: (this.bundle as any).menu?.requestApplication || 'طلب ترشح', icon: 'pi pi-fw pi-file-edit', routerLink: ['/request'] },
                    { label: (this.bundle as any).menu?.insertCertificates || 'إدراج الشهائد', icon: 'pi pi-fw pi-upload', routerLink: ['/request/certificates'], visible: certEnabled },
                    { label: (this.bundle as any).menu?.insertDocuments || 'إدراج الوثائق', icon: 'pi pi-fw pi-upload', routerLink: ['/request/documents'], visible: docsEnabled }
                ]
            }
        ];
    }
}
