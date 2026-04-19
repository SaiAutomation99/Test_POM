/**
 * 
 */
package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



/**
 * 
 */
public class GooglePage {
	
	WebDriver driver;
	
	public GooglePage(WebDriver driver) {
		
		
		this.driver=driver;
	}
	
	
	/*
	@FindBy(xpath = "//input[@id='username']") WebElement username;
	@FindBy(xpath = "//input[@id='password']") WebElement password;
	@FindBy(xpath = "//input[@id='submit']") WebElement submit;*/
	
	
	
	
	By username=By.xpath("//input[@id='username']");
	By password=By.xpath("//input[@id='password']");
	By submit=By.xpath("//button[@id='submit']");

	
	public void enterData() {
		
		
	
		driver.findElement(username).sendKeys("student");
		driver.findElement(password).sendKeys("Password123");
		driver.findElement(submit).click();
	}

	
	
	

}
