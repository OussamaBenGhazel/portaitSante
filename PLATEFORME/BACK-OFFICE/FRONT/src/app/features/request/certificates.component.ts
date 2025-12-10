import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { MessageService } from 'primeng/api';
import { BundleService } from '../../services/bundle.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-certificates',
  templateUrl: './certificates.component.html',
  styleUrls: ['./certificates.component.scss']
})
export class CertificatesComponent implements OnInit {
  types: any[] = [];
  selectedType: any = null;
  uploaded: any[] = [];
  requestNumber: string | null = null;
  resetUploader = true;
  bundle: any = {};

  constructor(private http: HttpClient, private router: Router, private messageService: MessageService, private bundleService: BundleService) {
    this.bundle = this.bundleService.getAll();
  }

  ngOnInit() {
    this.requestNumber = sessionStorage.getItem('requestNumber');
    this.http.get<any>(`${environment.baseApi}/certificates/types`).subscribe(res => {
      this.types = res.data || res;
    });
    sessionStorage.setItem('certificatesVisible', 'true');

    const savedCerts = sessionStorage.getItem('pendingCertificates');
    if (savedCerts) {
      try {
        this.uploaded = JSON.parse(savedCerts);
      } catch (e) {
        console.error('Error loading saved certificates:', e);
      }
    }
  }

  async upload(event: any) {
    if (!this.selectedType) {
      this.messageService.add({ severity: 'warn', summary: this.bundle.warningTitle, detail: this.bundle.selectCertificateTypeRequired });
      this.resetUploader = false; setTimeout(() => this.resetUploader = true);
      return;
    }
    if (!event.files || event.files.length === 0) {
      this.messageService.add({ severity: 'warn', summary: this.bundle.warningTitle, detail: this.bundle.uploadCertificateRequired });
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
      sessionStorage.setItem('pendingCertificates', JSON.stringify(this.uploaded));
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
    sessionStorage.setItem('pendingCertificates', JSON.stringify(this.uploaded));
  }
  onNext() {
    if (this.uploaded.length === 0) {
      this.messageService.add({ severity: 'error', summary: this.bundle.errorTitle, detail: this.bundle.uploadCertificateRequired });
      return;
    }
    sessionStorage.setItem('documentsVisible', 'true');
    this.router.navigate(['/request/documents']);
  }
}
