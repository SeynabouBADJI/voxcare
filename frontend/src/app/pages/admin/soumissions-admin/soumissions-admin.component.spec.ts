import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SoumissionsAdminComponent } from './soumissions-admin.component';

describe('SoumissionsAdminComponent', () => {
  let component: SoumissionsAdminComponent;
  let fixture: ComponentFixture<SoumissionsAdminComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SoumissionsAdminComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SoumissionsAdminComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
