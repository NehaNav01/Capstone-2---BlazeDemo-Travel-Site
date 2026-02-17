package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage {

    WebDriver driver;

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }

    By heading = By.tagName("h1");

    public boolean isBookingConfirmed() {
    	
        return driver.findElement(heading)
                .getText().contains("Thank you for your purchase");
    }
}
