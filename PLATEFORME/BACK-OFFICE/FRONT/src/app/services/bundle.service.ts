import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { firstValueFrom } from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class BundleService {
    private bundleData: any = {};

    constructor(private http: HttpClient) { }

    async loadBundle(): Promise<any> {
        try {
            const text = await firstValueFrom(
                this.http.get('assets/bundle.properties', { responseType: 'text' })
            );

            this.bundleData = this.parseProperties(text);
            return this.bundleData;
        } catch (err) {
            console.error('Failed to load bundle from assets:', err);
            return {};
        }
    }

    private parseProperties(text: string): any {
        const lines = text.split('\n');
        const result: any = {};

        lines.forEach(line => {
            line = line.trim();
            if (line && !line.startsWith('#')) {
                const separatorIndex = line.indexOf('=');
                if (separatorIndex > 0) {
                    const key = line.substring(0, separatorIndex).trim();
                    const value = line.substring(separatorIndex + 1).trim();

                    const finalKey = key.startsWith('bundle.') ? key.substring(7) : key;
                    result[finalKey] = value;
                }
            }
        });

        return result;
    }

    get(key: string): any {
        return this.bundleData?.[key] || '';
    }

    getAll(): any {
        return this.bundleData || {};
    }

    getGenderOptions(): any[] {
        return [
            { label: this.get('gender.male.label'), value: this.get('gender.male.value') },
            { label: this.get('gender.female.label'), value: this.get('gender.female.value') }
        ];
    }

    getMaritalStatusOptions(): any[] {
        return [
            { label: this.get('maritalStatus.single.label'), value: this.get('maritalStatus.single.value') },
            { label: this.get('maritalStatus.married.label'), value: this.get('maritalStatus.married.value') },
            { label: this.get('maritalStatus.widowed.label'), value: this.get('maritalStatus.widowed.value') },
            { label: this.get('maritalStatus.divorced.label'), value: this.get('maritalStatus.divorced.value') }
        ];
    }

    getPrereqMessages(): any {
        return {
            delegationNeedsState: this.get('prereqMessages.delegationNeedsState'),
            postalNeedsDelegation: this.get('prereqMessages.postalNeedsDelegation')
        };
    }
}
