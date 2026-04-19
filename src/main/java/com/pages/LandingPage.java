/**
 * 
 */
package com.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * 
 */
public class LandingPage {
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		this.driver=driver;
		
		
	}
	
	By logoutbutton=By.xpath("//a[text()='Log out']");
	
	public void logout() {
		
		
		driver.findElement(logoutbutton).click();
	}
	
	
	

}
