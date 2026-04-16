package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShareRequirement extends BasePage {
	
	//FInding elements using locators
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	
	@FindBy(xpath = "//a[@class='mb-header__sub__tabs__link js-menu-link'][contains(text(),'Rent')]")
	private WebElement rent_tab;
	
	@FindBy(xpath = "//a[normalize-space()='Share Requirement']")
	private WebElement share_requirement_button;
	
	@FindBy(xpath = "//input[@id='textPropertySell']")
	private WebElement property_type;
	
	@FindBy(xpath = "//label[@for='propertyTypeSell_10017'][contains(text() , 'Villa')]")
	private WebElement property_villa;
	
	@FindBy(xpath = "//input[@id='budgetBuyDDList']")
	private WebElement select_budget;
	
	@FindBy(xpath = "//label[normalize-space()='40 - 50 Lac']")
	private WebElement budget_dropdown;
	
	@FindBy(xpath = "//input[@id='textBedRoom']")
	private WebElement select_bedroom;
	
	@FindBy(xpath = "//label[normalize-space()='3']")
	private WebElement bedroom_type;
	
	@FindBy(xpath = "//label[normalize-space()='Ready to Move']")
	private WebElement ready_radio;
	
	@FindBy(xpath = "//input[@id='floorPref']")
	private WebElement floor_pref;
	
	@FindBy(xpath = "//li[@value='1203413']")
	private WebElement select_floor;
	
	@FindBy(xpath = "//input[@id='unitDDList']")
	private WebElement select_square_feet;
	
	@FindBy(xpath = "//div[@id='coveredArea']//div[@class='formCom ML10']")
	private WebElement area_dropdown;
	

	@FindBy(css = "div[id='coveredArea'] div[class='range rangeMin'] li:nth-child(2)")
	private WebElement area_selsect;
	
	@FindBy(xpath = "//div[@class='formLabel'][normalize-space()='Property Type']")
	private WebElement click1;
	
	@FindBy(xpath = "//div[@class='formLabel'][normalize-space()='Budget']")
	private WebElement click2;
	
	@FindBy(xpath = "//div[normalize-space()='Bedroom']")
	private WebElement click3;
	
	@FindBy(xpath = "//input[@id='keyword']")
	private WebElement input_location;
	
	@FindBy(xpath = "//input[@id='postReqLoginSubmit']")
	private WebElement send_button;
	
	// Constructor to initialize WebDriver and page elements using PageFactory
	public ShareRequirement(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void clickShareRequirement() throws InterruptedException {
		rent_tab.click();
		//Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(share_requirement_button));
	    wait.until(ExpectedConditions.elementToBeClickable(share_requirement_button)).click();
		//share_requirement_button.click();
	}
	
	public void enterDetails() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(property_type));
	    wait.until(ExpectedConditions.elementToBeClickable(property_type)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(property_villa));
	    wait.until(ExpectedConditions.elementToBeClickable(property_villa)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(click1));
	    wait.until(ExpectedConditions.elementToBeClickable(click1)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(select_budget));
	    wait.until(ExpectedConditions.elementToBeClickable(select_budget)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(budget_dropdown));
	    wait.until(ExpectedConditions.elementToBeClickable(budget_dropdown)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(click2));
	    wait.until(ExpectedConditions.elementToBeClickable(click2)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(select_bedroom));
	    wait.until(ExpectedConditions.elementToBeClickable(select_bedroom)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(bedroom_type));
	    wait.until(ExpectedConditions.elementToBeClickable(bedroom_type)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(click3));
	    wait.until(ExpectedConditions.elementToBeClickable(click3)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(click3));
	    wait.until(ExpectedConditions.elementToBeClickable(click3)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(ready_radio));
	    wait.until(ExpectedConditions.elementToBeClickable(ready_radio)).click();
	    
	    wait.until(ExpectedConditions.visibilityOf(input_location));
	    wait.until(ExpectedConditions.elementToBeClickable(input_location)).click();
	    input_location.sendKeys("Mumbai");
	    
	    wait.until(ExpectedConditions.visibilityOf(send_button));
	    wait.until(ExpectedConditions.elementToBeClickable(send_button)).click(); 
	    
//		property_type.click();
//		Thread.sleep(2000);
//		property_villa.click();
//		Thread.sleep(2000);
//		click1.click();
//		Thread.sleep(2000);
//		select_budget.click();
//		Thread.sleep(2000);
//		budget_dropdown.click();
//		Thread.sleep(2000);
//		click2.click();
//		Thread.sleep(2000);
//		select_bedroom.click();
//		Thread.sleep(2000);
//		bedroom_type.click();
//		Thread.sleep(2000);
//		click3.click();
//		Thread.sleep(2000);
//		ready_radio.click();
//		Thread.sleep(2000);
//		input_location.click();
//		input_location.sendKeys("Mumbai");
//		Thread.sleep(2000);
//		send_button.click();
	}
	
	
}
