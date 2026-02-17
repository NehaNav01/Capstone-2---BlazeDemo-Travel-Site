package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {
	WebDriver driver;
	
	public PurchasePage(WebDriver driver) {
		this.driver=driver;
	}

    By name = By.id("inputName");
    By address = By.id("address");
    By city = By.id("city");
    By cardNumber = By.id("creditCardNumber");
   By purchaseBtn = By.cssSelector("input.btn.btn-primary");


    public void enterDetails(String n, String add, String c, String card) {
        driver.findElement(name).sendKeys(n);
        driver.findElement(address).sendKeys(add);
        driver.findElement(city).sendKeys(c);
        driver.findElement(cardNumber).sendKeys(card);
    }

    public void purchaseFlight() {
        driver.findElement(purchaseBtn).click();
    
	}

	public void clickPurchase() {
		// TODO Auto-generated method stub
		
	}

}
