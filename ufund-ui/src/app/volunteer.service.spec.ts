import {TestBed} from '@angular/core/testing';
import {VolunteerBlockService} from './volunteer.service';

describe('VolunteerService', () => {
  let service: VolunteerBlockService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(VolunteerBlockService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});