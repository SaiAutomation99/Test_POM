/**
 * 
 */
package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * 
 */
public class Page1 extends BasePage{

	/**
	 * @param driver
	 */
	
	WebDriver driver;
	public Page1(WebDriver driver) {
		super(driver);
		this.driver=driver;
		
		
		PageFactory.initElements(driver, this);
		
	
	}
	
	@FindBy(xpath = "//textarea[@class='gLFyf']") WebElement textbox;
	
	
	public void m1() {
		
		ElementClick(textbox);
	}
	
	
	

	/**
	 * @param driver
	 */
	
	
	
	
	
	
	

}
