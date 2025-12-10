import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, AbstractControl, ValidationErrors } from '@angular/forms';
import { BundleService } from '../../services/bundle.service';
import { AuthService } from '../../services/auth.service';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, of, timer } from 'rxjs';
import { map, switchMap, catchError } from 'rxjs/operators';
import { MessageService } from 'primeng/api';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-request-form',
  templateUrl: './request-form.component.html',
  styleUrls: ['./request-form.component.scss']
})
export class RequestFormComponent implements OnInit {
  bundle: any = {};
  form: FormGroup;
  private generated = false;
  genderOptions: any[] = [];
  maritalOptions: any[] = [];
  wilayaDialog = false;
  delegationDialog = false;
  postalDialog = false;
  wilayas: any[] = [];
  delegations: any[] = [];
  postals: any[] = [];
  today: Date = new Date();
  prereqMsg: any = {};
  delegationPrereqError = false;
  postalPrereqError = false;
  showMeta = false;
  birthDays: any[] = [];
  idDays: any[] = [];


  selectedConcour: any = null;
  months: any[] = [];
  years: any[] = [];


  selectedBirthDay: number | null = null;
  selectedBirthMonth: number | null = null;
  selectedBirthYear: number | null = null;


  selectedIdDay: number | null = null;
  selectedIdMonth: number | null = null;
  selectedIdYear: number | null = null;

  constructor(private fb: FormBuilder, private http: HttpClient, private router: Router, private messageService: MessageService, private bundleService: BundleService, private authService: AuthService) {

    this.bundle = this.bundleService.getAll();
    this.genderOptions = this.bundleService.getGenderOptions();
    this.maritalOptions = this.bundleService.getMaritalStatusOptions();
    this.prereqMsg = this.bundleService.getPrereqMessages();

    this.months = [
      { label: 'جانفي', value: 1 }, { label: 'فيفري', value: 2 }, { label: 'مارس', value: 3 },
      { label: 'أفريل', value: 4 }, { label: 'ماي', value: 5 }, { label: 'جوان', value: 6 },
      { label: 'جويلية', value: 7 }, { label: 'أوت', value: 8 }, { label: 'سبتمبر', value: 9 },
      { label: 'أكتوبر', value: 10 }, { label: 'نوفمبر', value: 11 }, { label: 'ديسمبر', value: 12 }
    ];
    const currentYear = new Date().getFullYear();
    this.years = Array.from({ length: 130 }, (_, i) => ({ label: (currentYear - i).toString(), value: currentYear - i }));


    this.birthDays = Array.from({ length: 31 }, (_, i) => ({ label: (i + 1).toString(), value: i + 1 }));
    this.idDays = Array.from({ length: 31 }, (_, i) => ({ label: (i + 1).toString(), value: i + 1 }));

    const dateNotAfterToday = (control: AbstractControl): ValidationErrors | null => {
      const v = control.value;
      if (!v) return null;
      const d = v instanceof Date ? v : new Date(v);
      const today = new Date();
      today.setHours(0, 0, 0, 0);
      return d > today ? { afterToday: true } : null;
    };

    const ageAtLeast18 = (control: AbstractControl): ValidationErrors | null => {
      const v = control.value;
      if (!v) return null;
      const birthDate = v instanceof Date ? v : new Date(v);
      const today = new Date();
      const age = today.getFullYear() - birthDate.getFullYear();
      const monthDiff = today.getMonth() - birthDate.getMonth();
      const dayDiff = today.getDate() - birthDate.getDate();
      const actualAge = monthDiff < 0 || (monthDiff === 0 && dayDiff < 0) ? age - 1 : age;
      return actualAge < 18 ? { underAge: true } : null;
    };

    const idIssueDateValid = (control: AbstractControl): ValidationErrors | null => {
      const idDate = control.value;
      const birthDate = this.form?.get('birthDate')?.value;
      if (!idDate || !birthDate) return null;
      const id = idDate instanceof Date ? idDate : new Date(idDate);
      const birth = birthDate instanceof Date ? birthDate : new Date(birthDate);
      const yearsDiff = id.getFullYear() - birth.getFullYear();
      const monthDiff = id.getMonth() - birth.getMonth();
      const dayDiff = id.getDate() - birth.getDate();
      const actualYears = monthDiff < 0 || (monthDiff === 0 && dayDiff < 0) ? yearsDiff - 1 : yearsDiff;
      return actualYears < 18 ? { idIssueTooEarly: true } : null;
    };
    const arabicPattern = /^[\u0600-\u06FF\s]+$/;
    const arabicWithNumbersPattern = /^[\u0600-\u06FF0-9\s]+$/;
    const frenchPattern = /^[A-Za-zÀ-ÿ\s]+$/;
    const frenchWithNumbersPattern = /^[A-Za-z0-9À-ÿ\s',.-]+$/;
    const emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

    const uniqueCinValidator = (control: AbstractControl): Observable<ValidationErrors | null> => {
      if (!control.value || control.invalid) return of(null);
      return timer(500).pipe(
        switchMap(() => this.http.post<boolean>(`${environment.baseApi}/condidature/check/cin`, { value: control.value })),
        map(exists => exists ? { nationalIdExists: true } : null),
        catchError(() => of({ serverError: true }))
      );
    };

    const uniqueEmailValidator = (control: AbstractControl): Observable<ValidationErrors | null> => {
      if (!control.value || control.invalid) return of(null);
      return timer(500).pipe(
        switchMap(() => this.http.post<boolean>(`${environment.baseApi}/condidature/check/email`, { value: control.value })),
        map(exists => exists ? { emailExists: true } : null),
        catchError(() => of({ serverError: true }))
      );
    };

    const uniquePhoneValidator = (control: AbstractControl): Observable<ValidationErrors | null> => {
      if (!control.value || control.invalid) return of(null);
      return timer(500).pipe(
        switchMap(() => this.http.post<boolean>(`${environment.baseApi}/condidature/check/phone`, { value: control.value })),
        map(exists => exists ? { phoneExists: true } : null),
        catchError(() => of({ serverError: true }))
      );
    };

    this.form = this.fb.group({
      requestNumber: [{ value: '', disabled: true }],
      requestStatus: [{ value: this.bundle['form.statusInProgress'] || 'قيد الإدخال', disabled: true }],
      firstName: ['', [Validators.required, Validators.pattern(arabicPattern)]],
      lastName: ['', [Validators.required, Validators.pattern(arabicPattern)]],
      firstNameFr: ['', [Validators.required, Validators.pattern(frenchPattern)]],
      lastNameFr: ['', [Validators.required, Validators.pattern(frenchPattern)]],
      birthDate: [null, [Validators.required, ageAtLeast18]],
      placeOfBirth: ['', [Validators.required, Validators.pattern(arabicPattern)]],
      stateCode: ['', [Validators.required]],
      stateName: [''],
      nationalId: ['', [Validators.required, Validators.pattern(/^\d{8}$/)], [uniqueCinValidator]],
      idIssueDate: [null, [Validators.required, dateNotAfterToday, idIssueDateValid]],
      idIssuePlace: ['', [Validators.required, Validators.pattern(arabicPattern)]],
      phone: ['', [Validators.required, Validators.pattern(/^\d{8}$/)], [uniquePhoneValidator]],
      email: ['', [Validators.required, Validators.pattern(emailPattern)], [uniqueEmailValidator]],
      address: ['', [Validators.required, Validators.pattern(arabicWithNumbersPattern)]],
      addressFr: ['', [Validators.required, Validators.pattern(frenchWithNumbersPattern)]],
      delegationCode: ['', [Validators.required]],
      delegationName: [''],
      postalCode: ['', [Validators.required]],
      postalName: [''],
      gender: [null, [Validators.required]],
      maritalStatus: [null, [Validators.required]],
      filiaire: [''],
      rang: [''],
      annee: [null],
      numAvis: ['']
    });

    const savedForm = sessionStorage.getItem('requestForm');
    if (!savedForm) {
      this.clearsessionStorage();
      this.generateRequestNumber();
    } else {
      const rn = sessionStorage.getItem('requestNumber');
      if (rn) {
        this.form.get('requestNumber')?.setValue(rn);
        this.generated = true;
      }
    }

    this.loadWilayas();
  }

  ngOnInit() {
    // Check authentication
    if (!this.authService.isAuthenticated()) {
      this.router.navigate(['/']);
      return;
    }

    // Get authenticated user's numId and pre-fill the nationalId field
    const numId = this.authService.getNumId();
    if (numId) {
      this.form.patchValue({ nationalId: numId });
      this.form.get('nationalId')?.disable();
    }

    // Load selected concour from sessionStorage
    const savedConcour = sessionStorage.getItem('selectedConcour');
    if (savedConcour) {
      try {
        this.selectedConcour = JSON.parse(savedConcour);
        this.form.patchValue({
          filiaire: this.selectedConcour.filiaire,
          rang: this.selectedConcour.rang,
          annee: this.selectedConcour.annee,
          numAvis: this.selectedConcour.numAvis
        });
      } catch (e) {
        console.error('Error loading selected concour:', e);
      }
    }

    const savedForm = sessionStorage.getItem('requestForm');
    if (savedForm) {
      try {
        const formData = JSON.parse(savedForm);

        if (formData.birthDate) {
          const d = new Date(formData.birthDate);
          this.selectedBirthDay = d.getDate();
          this.selectedBirthMonth = d.getMonth() + 1;
          this.selectedBirthYear = d.getFullYear();
          this.updateDaysOptions('birth');
          formData.birthDate = new Date(formData.birthDate);
        }
        if (formData.idIssueDate) {
          const d = new Date(formData.idIssueDate);
          this.selectedIdDay = d.getDate();
          this.selectedIdMonth = d.getMonth() + 1;
          this.selectedIdYear = d.getFullYear();
          this.updateDaysOptions('id');
          formData.idIssueDate = new Date(formData.idIssueDate);
        }

        this.form.patchValue(formData);
      } catch (e) {
        console.error('Error loading saved form data:', e);
      }
    }
  }

  updateDaysOptions(type: 'birth' | 'id') {
    let month, year;
    if (type === 'birth') {
      month = this.selectedBirthMonth;
      year = this.selectedBirthYear;
    } else {
      month = this.selectedIdMonth;
      year = this.selectedIdYear;
    }

    if (month && year) {
      const daysInMonth = new Date(year, month, 0).getDate();
      const daysArray = Array.from({ length: daysInMonth }, (_, i) => ({ label: (i + 1).toString(), value: i + 1 }));

      if (type === 'birth') {
        this.birthDays = daysArray;
        if (this.selectedBirthDay && this.selectedBirthDay > daysInMonth) {
          this.selectedBirthDay = null;
        }
      } else {
        this.idDays = daysArray;
        if (this.selectedIdDay && this.selectedIdDay > daysInMonth) {
          this.selectedIdDay = null;
        }
      }
    }

    this.updateDate(type);
  }

  generateRequestNumber() {
    const year = new Date().getFullYear();
    const seq = (Math.floor(Math.random() * 9000) + 1000).toString();
    const rn = `EXT/${seq}/${year}`;
    this.form.get('requestNumber')?.setValue(rn);
    sessionStorage.setItem('requestNumber', rn);
    this.generated = true;
  }

  updateDate(type: 'birth' | 'id') {
    let day, month, year;
    if (type === 'birth') {
      day = this.selectedBirthDay;
      month = this.selectedBirthMonth;
      year = this.selectedBirthYear;
    } else {
      day = this.selectedIdDay;
      month = this.selectedIdMonth;
      year = this.selectedIdYear;
    }

    if (day && month && year) {
      const date = new Date(year, month - 1, day);
      if (type === 'birth') {
        this.form.get('birthDate')?.setValue(date);
        this.form.get('birthDate')?.markAsTouched();
      } else {
        this.form.get('idIssueDate')?.setValue(date);
        this.form.get('idIssueDate')?.markAsTouched();
      }
    } else {
      if (type === 'birth') {
        this.form.get('birthDate')?.setValue(null);
      } else {
        this.form.get('idIssueDate')?.setValue(null);
      }
    }
  }

  clearsessionStorage() {
    sessionStorage.removeItem('requestForm');
    sessionStorage.removeItem('requestNumber');
    sessionStorage.removeItem('certificatesVisible');
    sessionStorage.removeItem('documentsVisible');
    sessionStorage.removeItem('pendingCertificates');
    sessionStorage.removeItem('pendingDocuments');
  }

  loadWilayas() {
    this.http.get<any>(`${environment.baseApi}/location/wilayas`).subscribe(res => {
      this.wilayas = res.data || res;
    });
  }

  openWilayaDialog() { this.wilayaDialog = true; }
  openDelegationDialog() {
    if (!this.form.get('stateCode')?.value) {
      this.delegationPrereqError = true;
      return;
    }
    this.delegationPrereqError = false;
    this.http.get<any>(`${environment.baseApi}/location/delegations/${this.form.get('stateCode')?.value}`).subscribe(res => {
      this.delegations = res.data || res; this.delegationDialog = true;
    });
  }
  openPostalDialog() {
    if (!this.form.get('delegationCode')?.value) {
      this.postalPrereqError = true;
      return;
    }
    this.postalPrereqError = false;
    this.http.get<any>(`${environment.baseApi}/location/postal-codes/${this.form.get('delegationCode')?.value}`).subscribe(res => {
      this.postals = res.data || res; this.postalDialog = true;
    });
  }

  selectWilaya(w: any) {
    this.form.patchValue({ stateCode: w.code, stateName: w.name, delegationCode: '', delegationName: '', postalCode: '', postalName: '' });
    this.wilayaDialog = false;
    this.delegationPrereqError = false;
    this.postalPrereqError = false;
  }
  selectDelegation(d: any) {
    this.form.patchValue({ delegationCode: d.code, delegationName: d.name, postalCode: '', postalName: '' });
    this.delegationDialog = false;
    this.postalPrereqError = false;
  }
  selectPostal(p: any) {
    this.form.patchValue({ postalCode: p.code, postalName: p.name });
    this.postalDialog = false;
  }

  onSubmit() {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.messageService.add({ severity: 'error', summary: 'خطأ', detail: this.bundle.required });
      return;
    }
    const payload = this.form.getRawValue();
    sessionStorage.setItem('requestForm', JSON.stringify(payload));
    sessionStorage.setItem('requestNumber', String(this.form.get('requestNumber')?.value || ''));
    sessionStorage.setItem('certificatesVisible', 'true');
    this.router.navigate(['/request/certificates']);
  }
}
