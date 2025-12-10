import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RequestFormComponent } from './request-form.component';
import { CertificatesComponent } from './certificates.component';
import { DocumentsComponent } from './documents.component';

const routes: Routes = [
  {
    path: '',
    component: RequestFormComponent
  },
  {
    path: 'certificates',
    component: CertificatesComponent
  },
  {
    path: 'documents',
    component: DocumentsComponent
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class RequestRoutingModule { }
