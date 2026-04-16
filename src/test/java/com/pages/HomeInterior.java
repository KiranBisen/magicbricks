package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.ExplicitWait;

public class HomeInterior extends BasePage{
	
	// Finding elements using locators
	@FindBy(xpath = "//a[@class='mb-header__sub__tabs__link js-menu-link'][contains(text(),'Rent')]")
	private WebElement rent_tab;
	
	@FindBy(xpath = "//a[contains(text(),'Property Services')]")
	private WebElement property_services_button;
	
	@FindBy(xpath = "//a[@href='https://www.magicbricks.com/home-interior/?inc=propservices_web']")
	private WebElement home_interior_option;
	
	@FindBy(xpath = "//a[@class='quote-card icon-1']//span[@class='cta-medium arrow-icn'][contains(text() ,'Calculate')]")
	private WebElement calculate_button;
	
	@FindBy(xpath = "//body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[2]/label[1]/span[1]")
	private WebElement bhk_radio;
	
	@FindBy(xpath = "//div[@class='kwpe__sublayout']//div[@class='kwpe__layout__card selectedCard']//span[@class='checkmark']")
	private WebElement small_bhk_button;

	@FindBy(xpath = "//button[@class = 'cta cta-filled'][contains(text() , 'Next')]")
	private WebElement next_button;
	
	@FindBy(xpath = "//input[@id='user-name']")
	private WebElement user_name;
	
	@FindBy(xpath = "//input[@id='phone']")
	private WebElement phone_number;
	
	@FindBy(xpath = "//input[@id='email']")
	private WebElement email;
	
	@FindBy(xpath = "//button[@class = 'cta cta-filled'][contains(text() ,'Get Free Estimate' )]")
	private WebElement submit_button;
	
	@FindBy(xpath = "//button[@class = 'cta cta-filled'][contains(text() , 'Verify')]")
	private WebElement verify_button;
	
	// Constructor to initialize WebDriver and page elements using PageFactory
	public HomeInterior(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void propertyService() {
		rent_tab.click();
		property_services_button = ExplicitWait.waitForElement(driver, 2, property_services_button);
		property_services_button.click();
		
		
		
	}
	
	public void homeInterior() throws InterruptedException {
		//home_interior_option = ExplicitWait.waitForElement(driver, 2, home_interior_option);
		Thread.sleep(5000);
		home_interior_option.click();
	}
	
	public void calculate() throws InterruptedException {
		//calculate_button = ExplicitWait.waitForElement(driver, 2, calculate_button);
		Thread.sleep(2000);
		calculate_button.click();
	}
	
	public void bhk() throws InterruptedException {
		bhk_radio.click();
		//small_bhk_button = ExplicitWait.waitForElement(driver, 2, small_bhk_button);
		Thread.sleep(1000);
		small_bhk_button.click();
		Thread.sleep(1000);
		//next_button = ExplicitWait.waitForElement(driver, 2, next_button);
		next_button.click();
		Thread.sleep(1000);
		//user_name = ExplicitWait.waitForElement(driver, 2, user_name);
		user_name.sendKeys("Kiran Bisen");
		Thread.sleep(1000);
		//phone_number = ExplicitWait.waitForElement(driver, 2, phone_number);
		phone_number.sendKeys("9834567532");
	    Thread.sleep(1000);
		//email = ExplicitWait.waitForElement(driver, 2, email);
		email.sendKeys("kiran@gmail.com");
		Thread.sleep(1000);
		//submit_button = ExplicitWait.waitForElement(driver, 2, submit_button);
		submit_button.click();
		Thread.sleep(1000);
		//verify_button = ExplicitWait.waitForElement(driver, 2, verify_button);
		verify_button.click();
		
	}
	
}
