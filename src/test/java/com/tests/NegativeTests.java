package com.tests;


import org.testng.annotations.Test;
import com.pages.HomePage;
import com.pages.PurchasePage;
import com.pages.ReservationPage;
import com.utils.BaseClass;

public class NegativeTests extends BaseClass {

    @Test(groups = {"negative"})
    public void blankCreditCard() {

        driver.get("https://blazedemo.com/");

        HomePage home = new HomePage(driver);
        home.SelectCities("Boston", "New York");
        home.findFlights();

        ReservationPage reserve = new ReservationPage(driver);
        reserve.reserveFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.enterDetails("Neha", "123 Street", "Patiala", "");
        purchase.purchaseFlight();

    }

    @Test(groups = {"negative"})
    public void nonNumericCard() {

        driver.get("https://blazedemo.com/");

        HomePage home = new HomePage(driver);
        home.SelectCities("Boston", "New York");
        home.findFlights();

        ReservationPage reserve = new ReservationPage(driver);
        reserve.reserveFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.enterDetails("Rahul", "456 Road", "Delhi", "abcd1234");
        purchase.purchaseFlight();

    }

    @Test(groups = {"negative"})
    public void sameDepartureDestination() {

        driver.get("https://blazedemo.com/");

        HomePage home = new HomePage(driver);
        home.SelectCities("Boston", "Boston");
        home.findFlights();
    }
}
