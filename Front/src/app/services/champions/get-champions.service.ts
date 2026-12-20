import { Injectable, WritableSignal } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { ChampionPerCategorieDTO } from '../../common/models/ChampionPerCategorieDTO';
import { Champion, ChampionData } from '../../common/models/championsInfos';
import { signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class GetChampionsService {
  constructor(private http: HttpClient) {}

  isFreeChampErrorSignal: WritableSignal<boolean> = signal<boolean>(false);

  getChampionsPerCategories(): Observable<ChampionPerCategorieDTO> {
    const url = `${environment.apiBaseUrl}/champions/per-categories`;
    return this.http.get<ChampionPerCategorieDTO>(url);
  }

  getMostRecentChampion(): Observable<Champion> {
    const url = `${environment.apiBaseUrl}/champions/mostRecent`;
    return this.http.get<Champion>(url);
  }
}
