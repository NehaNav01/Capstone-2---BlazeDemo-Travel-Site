package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservationPage {

    WebDriver driver;

    public ReservationPage(WebDriver driver) {
        this.driver = driver;
    }

    By chooseFlightBtn = By.xpath("(//input[@value='Choose This Flight'])[1]");

    public void reserveFlight() {
        driver.findElement(chooseFlightBtn).click();
    }
}
