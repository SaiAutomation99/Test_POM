/**
 * 
 */
package com.testpages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * 
 */
public class EndToEndTestClass{
	
	public Logger log=LogManager.getLogger(EndToEndTestClass.class);
	/**
	 * @param driver
	 */
	public  WebDriver driver;

	

	@BeforeMethod
	public void intialization() {
		
		 driver=new ChromeDriver();

		 
	}
	
	@AfterMethod
	public void tearDown() {
		
		
		if(driver!=null) {
			
			driver.quit();
			log.info("driver is closed successfully");
		}else {
			log.error("driver is null hence driver is not closed");
			
		}
	}
			

}
