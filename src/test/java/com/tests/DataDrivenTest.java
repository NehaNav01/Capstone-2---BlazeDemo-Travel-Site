package com.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.pages.HomePage;
import com.pages.PurchasePage;
import com.pages.ReservationPage;
import com.utils.BaseClass;

public class DataDrivenTest extends BaseClass {

	@Test(dataProvider = "userData", groups = {"data-driven"})
	public void bookingWithMultipleUsers(String name, String address, String city, String card) {


       
        HomePage home = new HomePage(driver);
        home.SelectCities("Boston", "New York");
        home.findFlights();

      
        ReservationPage reserve = new ReservationPage(driver);
        reserve.reserveFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.enterDetails(name, address, city, card);
        purchase.purchaseFlight();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("https://blazedemo.com/confirmation.ph"));


    }

    @DataProvider(name="userData", parallel=false)

    public Object[][] getData() {
        return new Object[][] {
            {"Neha", "123 Street", "Patiala", "4111111111111111"},
            {"Rahul", "456 Road", "Delhi", "4222222222222222"},
            {"Simran", "789 Avenue", "Chandigarh", "4333333333333333"}
        };
    }
}
