import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ConcoursService, LineAvis } from './concours.service';
import { BundleService } from '../../services/bundle.service';
import { AuthService } from '../../services/auth.service';
import { MessageService } from 'primeng/api';

@Component({
    selector: 'app-concours-list',
    templateUrl: './concours-list.component.html',
    styleUrls: ['./concours-list.component.scss']
})
export class ConcoursListComponent implements OnInit {
    bundle: any = {};
    concours: LineAvis[] = [];
    loading = false;
    showAuthDialog = false;
    selectedConcourForAuth: LineAvis | null = null;

    constructor(
        private concoursService: ConcoursService,
        private router: Router,
        private bundleService: BundleService,
        private authService: AuthService,
        private messageService: MessageService
    ) {
        this.bundle = this.bundleService.getAll();
    }

    ngOnInit(): void {
        this.loading = true;
        this.concoursService.getAll().subscribe({
            next: (data) => {
                this.concours = data;
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    isOpen(concour: LineAvis): boolean {
        if (!concour.dateCloture) {
            return true;
        }
        const today = new Date();
        today.setHours(0, 0, 0, 0);
        const closeDate = new Date(concour.dateCloture);
        closeDate.setHours(23, 59, 59, 999);

        const isOpen = today <= closeDate;

        return isOpen;
    }

    getDaysRemaining(concour: LineAvis): number {
        if (!concour.dateCloture) {
            return 0;
        }
        const today = new Date();
        today.setHours(0, 0, 0, 0);
        const closeDate = new Date(concour.dateCloture);
        closeDate.setHours(0, 0, 0, 0);
        const diff = closeDate.getTime() - today.getTime();
        const days = Math.ceil(diff / (1000 * 60 * 60 * 24));
        return days > 0 ? days : 0;
    }

    onRegister(concour: LineAvis): void {
        this.selectedConcourForAuth = concour;
        this.showAuthDialog = true;
    }

    onCheckStatus(concour: LineAvis): void {
        this.selectedConcourForAuth = concour;
        this.showAuthDialog = true;
    }

    onAuthSuccess(numId: string): void {
        if (this.selectedConcourForAuth) {
            const concourData = {
                filiaire: this.selectedConcourForAuth.filiaire,
                rang: this.selectedConcourForAuth.rang,
                annee: this.selectedConcourForAuth.annee,
                numAvis: this.selectedConcourForAuth.numAvis
            };

            sessionStorage.setItem('selectedConcour', JSON.stringify(concourData));

            this.router.navigate(['/request']);
        }
    }
}
