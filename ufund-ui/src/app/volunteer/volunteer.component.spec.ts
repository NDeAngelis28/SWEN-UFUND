import { ComponentFixture, TestBed } from '@angular/core/testing';
import { VolunteerComponent } from './volunteer.component';
import { VolunteerService } from '../volunteer.service';
import { BasketService } from '../basket.service';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { RouterTestingModule } from '@angular/router/testing';
import { of, throwError } from 'rxjs';
import { VolunteerBlock } from '../volunteerBlock';
import { User } from '../user';

describe('VolunteerComponent', () => {
  let component: VolunteerComponent;
  let fixture: ComponentFixture<VolunteerComponent>;
  let mockVolunteerService: jasmine.SpyObj<VolunteerService>;
  let mockBasketService: jasmine.SpyObj<BasketService>;

  beforeEach(async () => {
    mockVolunteerService = jasmine.createSpyObj('VolunteerService', [
      'getAllBlocks',
      'add',
      'signUp',
      'removeSignUp',
      'delete',
      'editBlock'
    ]);
    mockBasketService = jasmine.createSpyObj('BasketService', ['getUser']);

    await TestBed.configureTestingModule({
      declarations: [VolunteerComponent],
      imports: [HttpClientTestingModule, RouterTestingModule],
      providers: [
        { provide: VolunteerService, useValue: mockVolunteerService },
        { provide: BasketService, useValue: mockBasketService }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(VolunteerComponent);
    component = fixture.componentInstance;
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  describe('ngOnInit', () => {
    it('should initialize volunteer times and user for admin', () => {
      const user: User = { username: 'admin', basket: 'someBasketValue' };
      const blocks: VolunteerBlock[] = [
      { date: 20241105, startTime: 10, maxVols: 5, signedUp: [] }
      ];

      mockBasketService.getUser.and.returnValue(of(user));
      mockVolunteerService.getAllBlocks.and.returnValue(of(blocks));

      component.ngOnInit();

      expect(mockBasketService.getUser).toHaveBeenCalled();
      expect(mockVolunteerService.getAllBlocks).toHaveBeenCalled();
      expect(component.admin).toBeTrue();
      expect(component.loggedIn).toBeTrue();
      expect(component.volunteerTimes).toEqual(blocks);
    });

    it('should reset user state on error', () => {
      mockBasketService.getUser.and.returnValue(throwError({ status: 500 }));

      component.ngOnInit();

      expect(component.admin).toBeFalse();
      expect(component.loggedIn).toBeFalse();
      expect(component.username).toBe('');
    });
  });

  describe('add', () => {
    it('should add a new volunteer block', () => {
      const newBlock: VolunteerBlock = { date: 20241105, startTime: 10, maxVols: 5, signedUp: [] };
      mockVolunteerService.add.and.returnValue(of(newBlock));

      component.add('2024', '11', '5', '10', '5');

      expect(mockVolunteerService.add).toHaveBeenCalled();
      expect(component.volunteerTimes).toContain(newBlock);
      expect(component.errorMessage).toBe('');
    });

    it('should handle invalid input', () => {
      component.add('', '11', '5', '10', '5');

      expect(component.errorMessage).toBe('Invalid Input');
      expect(mockVolunteerService.add).not.toHaveBeenCalled();
    });

    it('should handle duplicate blocks', () => {
      component.volunteerTimes = [{ date: 20241105, startTime: 10, maxVols: 5, signedUp: [] }];
      component.add('2024', '11', '5', '10', '5');

      expect(component.errorMessage).toBe('This volunteer time already exists...');
      expect(mockVolunteerService.add).not.toHaveBeenCalled();
    });
  });

  describe('signUp', () => {
    it('should sign up a user for a volunteer block', () => {
      component.username = 'testUser';
      const block: VolunteerBlock = { date: 20241105, startTime: 10, maxVols: 5, signedUp: [] };

      mockVolunteerService.signUp.and.returnValue(of(block));

      component.signUp(block);

      expect(mockVolunteerService.signUp).toHaveBeenCalledWith(block);
      expect(block.signedUp).toContain('testUser');
    });
  });

  describe('unsignUp', () => {
    it('should remove a user sign-up from a volunteer block', () => {
      component.username = 'testUser';
      const block: VolunteerBlock = { date: 20241105, startTime: 10, maxVols: 5, signedUp: ['testUser'] };
    
      // Mocking removeSignUp to return a VolunteerBlock
      mockVolunteerService.removeSignUp.and.returnValue(of(block));
    
      component.unsignUp(block);
    
      expect(mockVolunteerService.removeSignUp).toHaveBeenCalledWith(block.date * 100 + block.startTime);
      expect(block.signedUp).not.toContain('testUser');
      });
    });

    describe('delete', () => {
      it('should delete a volunteer block', () => {
        const block: VolunteerBlock = { date: 20241105, startTime: 10, maxVols: 5, signedUp: [] };
        component.volunteerTimes = [block];
    
        // Mocking delete to return a VolunteerBlock
        mockVolunteerService.delete.and.returnValue(of(block));
    
        component.delete(block);
    
        expect(mockVolunteerService.delete).toHaveBeenCalledWith(block.date, block.startTime);
        expect(component.volunteerTimes).not.toContain(block);
      });
    });
    
  describe('formatDate', () => {
    it('should format date correctly', () => {
      const date = 20241105;
      expect(component.formatDate(date)).toBe('2024/11/05');
    });
  });

  describe('formatTime', () => {
    it('should format time correctly for AM', () => {
      const time = 10;
      expect(component.formatTime(time)).toBe('10:00am - 11:00am');
    });

    it('should format time correctly for PM', () => {
      const time = 15;
      expect(component.formatTime(time)).toBe('3:00pm - 4:00pm');
    });
  });

  describe('validateInput', () => {
    it('should validate correct input', () => {
      expect(component.validateInput('2024', '11', '5', '10', '5')).toBeTrue();
    });

    it('should invalidate empty input', () => {
      expect(component.validateInput('', '11', '5', '10', '5')).toBeFalse();
    });

    it('should invalidate non-numeric input', () => {
      expect(component.validateInput('2024', 'abc', '5', '10', '5')).toBeFalse();
    });
  });
});