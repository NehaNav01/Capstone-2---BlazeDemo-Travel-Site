package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;


public class HomePage{
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
	this.driver= driver;
	}
	
	By DepCity=By.name("fromPort");
	By ArrCity=By.name("toPort");
	By btn=By.cssSelector("input[type='submit']");
			
	
	public void SelectCities(String from,String to) {
		new Select(driver.findElement(DepCity)).selectByVisibleText(from);
		new Select(driver.findElement(ArrCity)).selectByVisibleText(to);
	
	}
	
	public void findFlights() {
		driver.findElement(btn).click();
		
		
	}

	
}
