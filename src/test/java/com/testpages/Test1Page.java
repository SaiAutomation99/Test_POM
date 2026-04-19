/**
 * 
 */
package com.testpages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.pages.Page1;
import com.utility.utilities;

/**
 * 
 */
public class Test1Page  extends BaseTest1{
	
	
	/**
	 * @param driver
	 */
	
	/**
	 * @param driver
	 */

	Page1 page1;
	utilities ult;
	@Test
	public void testClass() {
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		 page1=new Page1(driver);
		page1.m1();
	//	driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("login page");
		
		List<WebElement> elemets=driver.findElements(By.xpath("//ul[@class='G43f7e']/li//following::div[@class='lnnVSe']"));
		for (WebElement webElement : elemets) {
			
			try {
			String str=webElement.getAttribute("aria-label");
			if(str!=null) {
			System.out.println(str);
			}
			}catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		 ult=new utilities(driver);
		ult.m2();
		
	}
	

}
