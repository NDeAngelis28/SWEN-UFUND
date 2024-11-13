import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { DashboardComponent } from './dashboard/dashboard.component';
import { CupboardComponent } from './cupboard/cupboard.component';
import { NeedDetailComponent } from './need-detail/need-detail.component';
import { FundingBasketComponent } from './funding-basket/funding-basket.component';
import { LoginComponent } from './login/login.component';
import { VolunteerComponent } from './volunteer/volunteer.component';
<<<<<<< HEAD
import { TopDonatorComponent } from './top-donator/top-donator.component';

const routes: Routes = [
  { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'detail/:name', component: NeedDetailComponent },
  { path: 'cupboard', component: CupboardComponent },
  { path: 'funding-basket', component: FundingBasketComponent },
  { path: 'login', component: LoginComponent },
  { path: 'volunteer', component: VolunteerComponent },
  { path: 'top-donator', component: TopDonatorComponent },
=======

const routes: Routes = [ 
{ path: '', redirectTo: '/dashboard', pathMatch: 'full' },
{ path: 'dashboard', component: DashboardComponent },
{ path: 'detail/:name', component: NeedDetailComponent },
{ path: 'cupboard', component: CupboardComponent },
{ path: 'funding-basket', component: FundingBasketComponent },
{ path: 'login', component: LoginComponent },
{path: 'volunteer', component: VolunteerComponent}

>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
