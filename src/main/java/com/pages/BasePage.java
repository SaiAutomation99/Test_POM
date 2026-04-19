/**
 * 
 */
package com.pages;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


/**
 * 
 */
public abstract class BasePage {
	
	
	

	public WebDriver driver;
	public WebDriverWait wait;
	public Actions action;
	public Logger log=LogManager.getLogger(BasePage.class);
	
	public BasePage(WebDriver driver) {
		
		this.driver=driver;
		
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		this.action=new Actions(driver);
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void ElementClick(WebElement element) {
		
		try {
			
			wait.until(ExpectedConditions.visibilityOf(element));
			action.moveToElement(element).click().build().perform();
			log.info("element is clickable",element);
		}catch (Exception e) {
			// TODO: handle exception
			log.error("not able to click the element",element,e);
			throw new RuntimeException("not able to click the element", e);
			
		}
		
	}
	
public String getTextfromElement(WebElement element) {
		
		try {
			
			wait.until(ExpectedConditions.visibilityOf(element));
			element.getText();
			log.info("element is clickable",element);
			return element.getText();
		}catch (Exception e) {
			// TODO: handle exception
			log.error("text is not able to find",element,e);
			
			throw new RuntimeException("not able to get the text from the element",e);
		}
	}

}
