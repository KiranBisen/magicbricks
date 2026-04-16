package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
	//initializing base URL
	public static String baseURL = "https://www.magicbricks.com/";
	
	// Finding elements using locators
	@FindBy(css= "div[class='mb-header__main__city js-menu-container'] a[class='mb-header__main__link js-menu-link']")
	private WebElement location_menu;
	
	@FindBy(xpath = "//div//li//a[contains(@href,'Bangalore')]")
	private WebElement banglore_location;
	
	// Constructor to initialize WebDriver and page elements using PageFactory	
	WebDriver driver;
	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void chooseLocation() throws InterruptedException {
		
		Actions action = new Actions(driver);
		Thread.sleep(2000);
		action.moveToElement(location_menu).click().perform();
		Thread.sleep(2000);
		action.moveToElement(banglore_location).click().perform();
	}
	
}
