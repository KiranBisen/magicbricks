package com.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PostProperty extends BasePage {

	// Finding elements using locators
	@FindBy(xpath = "//div[@class='mb-header__main__postproperty']//a[1]")
	private WebElement post_property_button;
	
	@FindBy(xpath = "//label[contains(text(), 'Owner')]")
	private WebElement owner_option;
	
	@FindBy(xpath = "//label[normalize-space()='List as PG']")
	private WebElement list_pg_option;
	
	@FindBy(xpath = "//button[contains(text(),'Start')]")
	private WebElement submit_button;
	
	@FindBy(xpath = "(//input[@id='ownerMobile'])[1]")
	private WebElement number_button;
	
	// Constructor to initialize WebDriver and page elements using PageFactory
	public PostProperty(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void post_property() throws InterruptedException {
		Thread.sleep(3000);
		post_property_button.click();
	}
	
	public void post_property_tab() throws InterruptedException {
		
		owner_option.click();
        list_pg_option.click();
        Thread.sleep(2000);
        number_button.sendKeys("0000000000");
        Thread.sleep(5000);
        String browserName = driver.getClass().getSimpleName().toLowerCase();
//        if (browserName.contains("edge")) {
//            // If the browser is Edge, click the submit button
//            submit_button.click();
//        } else {
//            // If the browser is not Edge, close the driver
//            driver.quit();
//        }
		//submit_button.click();
		
		
	}
	
	public void submit_button() {
		submit_button.click();
	}
}
