import { ComponentFixture, TestBed } from '@angular/core/testing';
import { App } from './app';
import { provideHttpClient } from '@angular/common/http';
import { GetChampionsService } from './services/champions/get-champions.service';
import { of } from 'rxjs';
import { GetVersionsService } from './services/versions/get-versions.service';
import { provideHttpClientTesting } from '@angular/common/http/testing';

describe('App', () => {
  let fixture: ComponentFixture<App>;
  let component: App;
  let getChampionService: GetChampionsService;
  let getVersionsService: GetVersionsService;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [GetChampionsService, GetVersionsService, provideHttpClient(), provideHttpClientTesting()],
    }).compileComponents();
    getChampionService = TestBed.inject(GetChampionsService);
    getVersionsService = TestBed.inject(GetVersionsService);
    fixture = TestBed.createComponent(App);
    component = fixture.componentInstance;
  });

  it('should create the app', () => {
    expect(component).toBeTruthy();
  });

  it('should render tab title', () => {
    expect(component.title).toEqual('league-infos');
  });

  it('should call getLastVersionLol and update lastVersionlolDTOSignal', () => {
    // GIVEN
    const getVersionsServiceSpy = spyOn(getVersionsService, 'getLastVersionLol').and.returnValue(of('14.10.2'));
    const lastVersionlolDTOSignalSpy = spyOn(getVersionsService.lastVersionlolDTOSignal, 'set').and.stub();

    // WHEN
    fixture.detectChanges();

    // THEN
    expect(getVersionsServiceSpy).toHaveBeenCalled();
    expect(lastVersionlolDTOSignalSpy).toHaveBeenCalledWith('14.10.2');
  });
});
