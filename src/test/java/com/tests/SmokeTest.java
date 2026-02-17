package com.tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.ConfirmationPage;
import com.pages.HomePage;
import com.pages.PurchasePage;
import com.pages.ReservationPage;
import com.utils.BaseClass;
public class SmokeTest extends BaseClass{
@Test(groups = {"smoke"})
public void bookFlightEndToEnd() {

    HomePage home = new HomePage(driver);
    home.SelectCities("Boston", "New York");
    home.findFlights();

    ReservationPage reserve = new ReservationPage(driver);
    reserve.reserveFlight();

    PurchasePage purchase = new PurchasePage(driver);
    purchase.enterDetails("Neha", "123 Street", "Patiala", "4111111111111111");
    purchase.purchaseFlight();

    ConfirmationPage confirm = new ConfirmationPage(driver);

    Assert.assertTrue(confirm.isBookingConfirmed(),
            "Booking failed! Confirmation page not displayed.");
}
}