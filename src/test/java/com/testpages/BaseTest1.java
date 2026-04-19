/**
 * 
 */
package com.testpages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * 
 */
public class BaseTest1 {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void intialization() {
		
		 driver=new ChromeDriver();
	}
	
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
		
	}
}
