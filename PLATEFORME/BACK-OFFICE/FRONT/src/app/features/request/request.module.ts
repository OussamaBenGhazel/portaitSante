import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { InputTextModule } from 'primeng/inputtext';
import { CalendarModule } from 'primeng/calendar';
import { DropdownModule } from 'primeng/dropdown';
import { DialogModule } from 'primeng/dialog';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { RequestRoutingModule } from './request-routing.module';
import { RequestFormComponent } from './request-form.component';

import { FileUploadModule } from 'primeng/fileupload';
import { CertificatesComponent } from './certificates.component';
import { DocumentsComponent } from './documents.component';
import { ToastModule } from 'primeng/toast';
import { MessageService } from 'primeng/api';



@NgModule({
  declarations: [RequestFormComponent, CertificatesComponent, DocumentsComponent],
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    InputTextModule,
    CalendarModule,
    DropdownModule,
    DialogModule,
    TableModule,
    ButtonModule,
    FileUploadModule,
    ToastModule,
    RequestRoutingModule
  ],
  providers: [MessageService]
})
export class RequestModule { }
