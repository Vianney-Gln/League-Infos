import { Component, computed, OnDestroy, OnInit, Signal, signal, WritableSignal } from '@angular/core';
import { GetChampionsService } from '../services/champions/get-champions.service';
import { Champion } from '../common/models/championsInfos';
import { CommonModule } from '@angular/common';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { HeroComponent } from './hero/hero.component';
import { Subscription } from 'rxjs';
import { GetVersionsService } from '../services/versions/get-versions.service';
import { CHAMPS_ERRORS } from '../common/constants/errors';

@Component({
  selector: 'app-home-component',
  standalone: true,
  imports: [CommonModule, NgbModule, HeroComponent],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss'],
})
export class HomeComponent implements OnInit, OnDestroy {
  constructor(
    private getChampionService: GetChampionsService,
    private getVersionsService: GetVersionsService,
  ) {}

  freeChampionSubscription: Subscription | null = null;

  freeChampionsDataSignal: WritableSignal<Champion[] | null> = signal<Champion[] | null>(null);
  freeChampionsForBeginnersDataSignal: WritableSignal<Champion[] | null> = signal<Champion[] | null>(null);
  allChampionDataSignal: WritableSignal<Champion[] | null> = signal<Champion[] | null>(null);

  isFreeChampsErrorSignal!: Signal<boolean>;
  lastVersionLolSignal: Signal<string> = signal('');
  champsErrorMsg = '';
  libelleTypeChamps: string = '';

  CHAMPION_TYPES = [
    { id: 0, type: '', libelle: 'Tous' },
    { id: 1, type: 'Assassin', libelle: 'Assassin' },
    { id: 2, type: 'Fighter', libelle: 'Combattant' },
    { id: 3, type: 'Mage', libelle: 'Mage' },
    { id: 4, type: 'Marksman', libelle: 'Tireur' },
    { id: 5, type: 'Support', libelle: 'Support' },
    { id: 6, type: 'Tank', libelle: 'Tank' },
    { id: 7, type: 'Free', libelle: 'Gratuits' },
    { id: 8, type: 'FreeBeginners', libelle: 'Gratuits jusque lv10' },
  ];

  champMode = signal<'all' | 'free' | 'freeBeginners' | string>('free');
  listChampions = computed<Champion[] | undefined>(() => {
    switch (this.champMode()) {
      case 'free':
        return this.freeChampionsDataSignal() ? this.freeChampionsDataSignal()! : [];
      case 'freeBeginners':
        return this.freeChampionsForBeginnersDataSignal() ? this.freeChampionsForBeginnersDataSignal()! : [];
      case 'all':
        return this.allChampionDataSignal() ? this.allChampionDataSignal()! : [];
      case 'Fighter':
        return this.allChampionDataSignal() ? this.allChampionDataSignal()!.filter((c) => c.tags.includes('Fighter')) : [];
      case 'Assassin':
        return this.allChampionDataSignal() ? this.allChampionDataSignal()!.filter((c) => c.tags.includes('Assassin')) : [];
      case 'Mage':
        return this.allChampionDataSignal() ? this.allChampionDataSignal()!.filter((c) => c.tags.includes('Mage')) : [];
      case 'Marksman':
        return this.allChampionDataSignal() ? this.allChampionDataSignal()!.filter((c) => c.tags.includes('Marksman')) : [];
      case 'Support':
        return this.allChampionDataSignal() ? this.allChampionDataSignal()!.filter((c) => c.tags.includes('Support')) : [];
      case 'Tank':
        return this.allChampionDataSignal() ? this.allChampionDataSignal()!.filter((c) => c.tags.includes('Tank')) : [];
    }
  });

  ngOnInit() {
    this.isFreeChampsErrorSignal = this.getChampionService.isFreeChampErrorSignal;
    this.lastVersionLolSignal = this.getVersionsService.lastVersionlolDTOSignal;
    this.freeChampionSubscription = this.getChampionService.getChampionsPerCategories().subscribe({
      next: (champs) => {
        this.freeChampionsDataSignal.set(champs.free);
        this.freeChampionsForBeginnersDataSignal.set(champs.freeForBeginners);
        this.allChampionDataSignal.set(champs.all);
        this.displayFreeChamps();
      },
      error: (err) => {
        this.getChampionService.isFreeChampErrorSignal.set(true);
        this.champsErrorMsg = CHAMPS_ERRORS;
        console.log(err);
      },
    });
  }

  sortTypeChamp(event: Event) {
    const select = event.target as HTMLSelectElement;
    const type = select.selectedOptions[0].getAttribute('value');

    if (!type) {
      this.displayAllChamps();
      return;
    }

    switch (type) {
      case 'Free':
        this.displayFreeChamps();
        break;
      case 'FreeBeginners':
        this.displayFreeChampsBeginners();
        break;
      default:
        this.displayChampsFilteredByType(type);
    }
  }

  private displayAllChamps() {
    this.champMode.set('all');
    this.libelleTypeChamps = `Tous les champions`;
  }

  private displayChampsFilteredByType(type: string) {
    this.champMode.set(type);
    this.libelleTypeChamps = `Champions - ${type}`;
  }

  private displayFreeChamps(): void {
    this.champMode.set('free');
    this.libelleTypeChamps = `Champions gratuits`;
  }

  private displayFreeChampsBeginners(): void {
    this.champMode.set('freeBeginners');
    this.libelleTypeChamps = 'Champions gratuits pour débutants';
  }

  ngOnDestroy(): void {
    if (this.freeChampionSubscription) {
      this.freeChampionSubscription.unsubscribe();
    }
  }
}
