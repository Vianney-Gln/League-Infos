import { Injectable, signal, WritableSignal } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root',
})
export class GetVersionsService {
  constructor(private http: HttpClient) {}

  lastVersionlolDTOSignal: WritableSignal<string> = signal<string>('');

  getLastVersionLol(): Observable<string> {
    const url = environment.apiBaseUrl + '/versions/last';
    return this.http.get(url, { responseType: 'text' });
  }
}
