/**
 * 
 */
package com.testpages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.pages.GooglePage;

/**
 * 
 */
public class GoogleTest {
	
	
	
	@Test
	public void m1() {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		GooglePage st=new GooglePage(driver);
		st.enterData();
		
		driver.close();
		
		
		
		
	}

}
