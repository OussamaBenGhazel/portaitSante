import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { MessageService } from 'primeng/api';
import { BundleService } from '../../services/bundle.service';
import { AuthService } from '../../services/auth.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-documents',
  templateUrl: './documents.component.html',
  styleUrls: ['./documents.component.scss']
})
export class DocumentsComponent implements OnInit {
  types: any[] = [];
  selectedType: any = null;
  uploaded: any[] = [];
  requestNumber: string | null = null;
  resetUploader = true;
  bundle: any = {};

  constructor(
    private http: HttpClient,
    private router: Router,
    private messageService: MessageService,
    private bundleService: BundleService,
    private authService: AuthService
  ) {
    this.bundle = this.bundleService.getAll();
  }

  ngOnInit() {
    this.requestNumber = sessionStorage.getItem('requestNumber');
    this.http.get<any>(`${environment.baseApi}/documents/types`).subscribe(res => {
      this.types = res.data || res;
    });
    sessionStorage.setItem('documentsVisible', 'true');
    const savedDocs = sessionStorage.getItem('pendingDocuments');
    if (savedDocs) {
      try {
        this.uploaded = JSON.parse(savedDocs);
      } catch (e) {
        console.error('Error loading saved documents:', e);
      }
    }
  }

  async upload(event: any) {
    if (!this.selectedType) {
      this.messageService.add({ severity: 'warn', summary: this.bundle.warningTitle, detail: this.bundle.selectDocumentTypeRequired });
      this.resetUploader = false; setTimeout(() => this.resetUploader = true);
      return;
    }
    if (!event.files || event.files.length === 0) {
      this.messageService.add({ severity: 'warn', summary: this.bundle.warningTitle, detail: this.bundle.uploadDocumentRequired });
      this.resetUploader = false; setTimeout(() => this.resetUploader = true);
      return;
    }

    const file: File = event.files[0];

    // Validate file type - only PDF allowed
    if (file.type !== 'application/pdf') {
      this.messageService.add({
        severity: 'error',
        summary: this.bundle.errorTitle,
        detail: this.bundle.invalidFileType
      });
      this.resetUploader = false; setTimeout(() => this.resetUploader = true);
      return;
    }

    try {
      const base64 = await this.toBase64(file);
      const item = { code: this.selectedType.code, libelle: this.selectedType.libelle, contentBase64: base64 };
      this.uploaded.push(item);
      sessionStorage.setItem('pendingDocuments', JSON.stringify(this.uploaded));
      this.selectedType = null;
      this.resetUploader = false; setTimeout(() => this.resetUploader = true);
      this.messageService.add({ severity: 'success', summary: this.bundle.successTitle, detail: this.bundle.uploadSuccess });
    } catch (error) {
      this.messageService.add({
        severity: 'error',
        summary: this.bundle.errorTitle,
        detail: this.bundle.fileUploadError
      });
      this.resetUploader = false; setTimeout(() => this.resetUploader = true);
    }
  }

  toBase64(file: File): Promise<string> {
    return new Promise((resolve, reject) => {
      const reader = new FileReader();
      reader.readAsDataURL(file);
      reader.onload = () => resolve(String(reader.result));
      reader.onerror = error => reject(error);
    });
  }
  remove(index: number) {
    if (index < 0 || index >= this.uploaded.length) return;
    this.uploaded.splice(index, 1);
    sessionStorage.setItem('pendingDocuments', JSON.stringify(this.uploaded));
  }
  finalize() {
    if (this.uploaded.length === 0) {
      this.messageService.add({ severity: 'error', summary: this.bundle.errorTitle, detail: this.bundle.uploadDocumentRequired });
      return;
    }
    const request = sessionStorage.getItem('requestForm');
    const certificates = sessionStorage.getItem('pendingCertificates');
    const documents = sessionStorage.getItem('pendingDocuments');
    const body = {
      request: request ? JSON.parse(request) : null,
      certificates: certificates ? JSON.parse(certificates) : [],
      documents: documents ? JSON.parse(documents) : []
    };
    this.http.post(`${environment.baseApi}/condidature/finalize`, body).subscribe({
      next: () => {
        this.messageService.add({ severity: 'success', summary: this.bundle.successTitle, detail: this.bundle.finalizeSuccess });


        sessionStorage.removeItem('requestForm');
        sessionStorage.removeItem('requestNumber');
        sessionStorage.removeItem('certificatesVisible');
        sessionStorage.removeItem('documentsVisible');
        sessionStorage.removeItem('pendingCertificates');
        sessionStorage.removeItem('pendingDocuments');
        sessionStorage.removeItem('selectedConcour');

        this.authService.logout();

        this.uploaded = [];
        this.selectedType = null;

        setTimeout(() => {
          this.router.navigate(['/']);
        }, 2000);
      },
      error: () => this.messageService.add({ severity: 'error', summary: this.bundle.errorTitle, detail: this.bundle.finalizeFailed })
    });
  }
}
