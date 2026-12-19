import { TestBed } from '@angular/core/testing';

import { GetVersionsService } from './get-versions.service';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { GET_VERSIONS_LOL_DRAGON_URL } from '../../common/constants/api-urls';
import { provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { environment } from '../../../environments/environment';

describe('GetVersionsService', () => {
  let service: GetVersionsService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [GetVersionsService, provideHttpClient(), provideHttpClientTesting()],
    });
    httpMock = TestBed.inject(HttpTestingController);
    service = TestBed.inject(GetVersionsService);
  });

  afterEach(() => httpMock.verify());

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should return the last Lol version', () => {
    // GIVEN
    const version = '15.11.1';

    // WHEN
    service.getLastVersionLol().subscribe((res) => {
      expect(res).toBe(version);
    });

    // THEN
    const url = environment.apiBaseUrl + '/versions/last';
    const req = httpMock.expectOne(url);
    expect(req.request.method).toBe('GET');
    req.flush(version);
  });
});
