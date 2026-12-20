import { TestBed } from '@angular/core/testing';
import { GetChampionsService } from './get-champions.service';
import { provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { ChampionPerCategorieDTO } from '../../common/models/ChampionPerCategorieDTO';

describe('GetChampionsService', () => {
  let service: GetChampionsService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [GetChampionsService, provideHttpClient(), provideHttpClientTesting()],
    }).compileComponents();
    service = TestBed.inject(GetChampionsService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should call getChampionsPerCategories with correct URL and headers', () => {
    // GIVEN
    const mockResponse: ChampionPerCategorieDTO = {
      free: [],
      freeForBeginners: [],
      all: [],
    } as ChampionPerCategorieDTO;

    // WHEN
    service.getChampionsPerCategories().subscribe((res) => {
      expect(res.free).toEqual([]);
      expect(res.freeForBeginners).toEqual([]);
      expect(res.all).toEqual([]);
    });

    // THEN
    const url = environment.apiBaseUrl + '/champions/per-categories';
    const req = httpMock.expectOne(url);
    expect(req.request.method).toBe('GET');
    req.flush(mockResponse);
  });

  it('should have isFreeChampErrorSignal initialized as false', () => {
    expect(service.isFreeChampErrorSignal()).toBeFalse();
  });
});
