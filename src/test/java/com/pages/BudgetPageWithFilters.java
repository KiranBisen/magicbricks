package com.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BudgetPageWithFilters extends BasePage{

	// Finding elements using locators
	@FindBy(xpath = "//a[@class='mb-header__sub__tabs__link js-menu-link'][contains(text(),'Rent')]")
	private WebElement rent_tab;
	
	@FindBy(xpath = "//a[contains(text(),'₹ 15,000 - ₹ 25,000')]")
	private WebElement boudget_tab;
	
	@FindBy(xpath = "//div[@class = 'title-ellipsis'][contains(text() , 'BHK')]")
	private WebElement bhk_button;
	
	@FindBy(xpath = "//label[@class = 'filter__common__component__item__label'][contains(text(),'2 BHK')]")
	private WebElement two_bhk_button;
	
	@FindBy(xpath = "//div[@class='filter__component topBhk activeFilter']//div[@class='filter__component__cta-done'][normalize-space()='Done']")
	private WebElement done_button;
	
	@FindBy(xpath = "//div[@class='filter__component__title more-title']")
	private WebElement more_filter_button;
	
	@FindBy(xpath = "//div[@id='moreFilterTitle_8']")
	private WebElement availability_button;
	
	@FindBy(xpath = "//label[contains(text(),'Immediately')]")
	private WebElement immediately_button;
	
	@FindBy(xpath = "//div[@class='filter__component__btn']")
	private WebElement show_result_button;
	
	
	@FindBy(xpath = "//div[@class='mb-srp__card preferred-agent']//h2[@title='2 BHK Apartment for Rent in Bagalur Main Road Bangalore']")
	private WebElement property_link;
	
	@FindBy(xpath = "//div[contains(@class,'mb-ldp__dtls__action')]//a[@class='mb-ldp__action--btn large btn-red'][normalize-space()='Contact Agent']")
	private WebElement contact_agent_button ;
	
	@FindBy(xpath = "//input[@id='userName']")
	private WebElement enter_name;

	@FindBy(xpath = "//input[@id='userEmail']")
	private WebElement enter_email;
	
	@FindBy(xpath = "//input[@id='userMobile']")
	private WebElement enter_number;
	

	@FindBy(xpath = "//div//button[@class = 'contact-form__btn' ]")
	private WebElement submit_button;
	
	@FindBy(xpath = "//button[@class='contact-form__btn']")
	private WebElement verify_button;
	
	
	
	// Constructor to initialize WebDriver and page elements using PageFactory
	public BudgetPageWithFilters(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void clickBudgetTab() throws InterruptedException {
		rent_tab.click();
		Thread.sleep(2000);
		boudget_tab.click();
	}
	
	public void selectFilter() throws InterruptedException {
		
        
        Thread.sleep(3000);
        bhk_button.click();
        
        Thread.sleep(3000);
        two_bhk_button.click();
        
        Thread.sleep(3000);
        done_button.click();
        
        Thread.sleep(3000);
        more_filter_button.click();
        
        Thread.sleep(3000);
        availability_button.click();
        
        Thread.sleep(3000);
        immediately_button.click();
        
        Thread.sleep(3000);
        show_result_button.click();
        
        Thread.sleep(3000);
        property_link.click();

        
	}
	
	public void clickAgentBtn() throws InterruptedException {
		Thread.sleep(3000);
        contact_agent_button.click();
	}
	
	public void propertyPage(String name , String email , String number) throws InterruptedException {
        Thread.sleep(1000);
        enter_name.sendKeys(name);

        Thread.sleep(1000);
        enter_email.sendKeys(email);
        
        Thread.sleep(1000);
        enter_number.sendKeys(number);
        
        Thread.sleep(2000);
        submit_button.click();

        Thread.sleep(15000);
        verify_button.click();
        
        
	}
	
	
	 
}
