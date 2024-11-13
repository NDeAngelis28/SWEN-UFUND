import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { CupboardComponent } from './cupboard/cupboard.component';
import { NeedDetailComponent } from './need-detail/need-detail.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { LoginComponent } from './login/login.component';
import { CheckoutComponent } from './checkout/checkout.component';
import { FundingBasketComponent } from './funding-basket/funding-basket.component';
import { VolunteerComponent } from './volunteer/volunteer.component';
<<<<<<< HEAD
<<<<<<< HEAD
import { TopDonatorComponent } from './top-donator/top-donator.component';
=======
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
=======
import { TopDonatorComponent } from './top-donator/top-donator.component';
>>>>>>> 43e03ebb45fea2f80a299e317afe0f961587884d

@NgModule({
  declarations: [
    AppComponent,
    CupboardComponent,
    NeedDetailComponent,
    DashboardComponent,
    CheckoutComponent,
    LoginComponent,
    FundingBasketComponent,
<<<<<<< HEAD
<<<<<<< HEAD
    VolunteerComponent,
    TopDonatorComponent,
=======
    VolunteerComponent
>>>>>>> 7f1b983daceceb24dd66c64dabdcdf11856e254e
=======
    VolunteerComponent,
    TopDonatorComponent,
>>>>>>> 43e03ebb45fea2f80a299e317afe0f961587884d
  ],
  imports: [BrowserModule, AppRoutingModule, FormsModule, HttpClientModule],
  bootstrap: [AppComponent],
})
export class AppModule {}
