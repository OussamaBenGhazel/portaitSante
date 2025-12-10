import { NgModule, APP_INITIALIZER } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HashLocationStrategy, LocationStrategy } from '@angular/common';
import { AppComponent } from './app.component';
import { AppRoutingModule } from './app-routing.module';
import { AppLayoutModule } from './layout/app.layout.module';
import { ConcoursListComponent } from './features/request/concours-list.component';
import { ConcoursService } from './features/request/concours.service';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { ReactiveFormsModule } from '@angular/forms';

import { BundleService } from './services/bundle.service';
import { AuthService } from './services/auth.service';
import { JwtInterceptor } from './interceptors/jwt.interceptor';
import { AuthDialogComponent } from './features/auth/auth-dialog.component';

// PrimeNG Modules
import { DialogModule } from 'primeng/dialog';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import { ToastModule } from 'primeng/toast';
import { MessageService } from 'primeng/api';

export function initializeBundle(bundleService: BundleService) {
    return () => {
        return bundleService.loadBundle();
    };
}

@NgModule({
    declarations: [
        AppComponent,
        ConcoursListComponent,
        AuthDialogComponent
    ],
    imports: [
        CommonModule,
        HttpClientModule,
        ReactiveFormsModule,
        AppRoutingModule,
        AppLayoutModule,
        DialogModule,
        InputTextModule,
        ButtonModule,
        ToastModule
    ],
    providers: [
        ConcoursService,
        AuthService,
        MessageService,
        { provide: LocationStrategy, useClass: HashLocationStrategy },
        {
            provide: APP_INITIALIZER,
            useFactory: initializeBundle,
            deps: [BundleService],
            multi: true
        },
        {
            provide: HTTP_INTERCEPTORS,
            useClass: JwtInterceptor,
            multi: true
        }
    ],
    bootstrap: [AppComponent]
})
export class AppModule { }
