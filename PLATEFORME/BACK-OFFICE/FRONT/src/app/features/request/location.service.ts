import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
@Injectable({ providedIn: 'root' })
export class LocationService {
  constructor(private http: HttpClient) {}
  wilayas() { return this.http.get<any>('/api/v1/location/wilayas'); }
  delegations(wilayaCode: string) { return this.http.get<any>(`/api/v1/location/delegations/${wilayaCode}`); }
  postalCodes(delegationCode: string) { return this.http.get<any>(`/api/v1/location/postal-codes/${delegationCode}`); }
}

