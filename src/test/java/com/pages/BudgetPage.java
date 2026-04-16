package com.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.ExplicitWait;

public class BudgetPage extends BasePage {
	List<String> w_List;
	
	// Creating a WebDriverWait instance with a 20-second timeout
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	
	// Finding elements using locators
	@FindBy(xpath = "//a[@class='mb-header__sub__tabs__link js-menu-link'][contains(text(),'Rent')]")
	private WebElement rent_tab;
	
	@FindBy(xpath = "//a[contains(text(),'Under ₹ 10,000')]")
	private WebElement priceButton;
	
	@FindBy(xpath = "//h2[@title= '1 BHK Apartment for Rent in Kalyan Nagar Bangalore']")
	private WebElement property_link;
	
	@FindBy(xpath = "//div[contains(@class,'mb-ldp__dtls__action')]//a[@class='mb-ldp__action--btn large btn-red'][normalize-space()='Contact Agent']")
	private WebElement contact_agent_button;
	
	@FindBy(xpath = "//label[@class = 'contact-form__label '][contains(text(),'Your Name')]")
	private WebElement name_text_box;

	@FindBy(xpath = "//label[@class = 'contact-form__label '][contains(text(),'Email')]")
	private WebElement email_text_box;
	
	@FindBy(xpath = "//label[@class = 'contact-form__label contact-form__label-no'][contains(text(),'Mobile Number')]")
	private WebElement mobile_number;
	
	@FindBy(xpath = "//button[normalize-space()='Get Contact Details']")
	private WebElement get_contact_details_button;
	
	@FindBy(xpath = "//button[normalize-space()='Verify']")
	private WebElement verify_button;
		
	// Constructor to initialize WebDriver and page elements using PageFactory
	public BudgetPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	   public void get_property() throws InterruptedException {
	    rent_tab.click();
		priceButton.click();	
	   }
	   
	   public void get_property_link() throws InterruptedException {
		   Thread.sleep(2000);
	        property_link.click();           
	   }
	   
	   public void contactAgent() throws InterruptedException {
		   Thread.sleep(3000);
		 // contact_agent_button = wait.until(ExpectedConditions.elementToBeClickable(contact_agent_button));
	      contact_agent_button.click();
	   }
	   

	   
	   public void getName(String name) throws InterruptedException {
		  // name_text_box = ExplicitWait.waitForElement(driver, 3,  name_text_box);
		  // name_text_box = wait.until(ExpectedConditions.elementToBeClickable(name_text_box));
		   Thread.sleep(3000);
		   name_text_box.click();
		   
		   RemoteWebDriver remotewebdriver = (RemoteWebDriver) driver;
		   remotewebdriver.executeScript("document.getElementById('userName').value='"+name+"';");
		    
	   }
	   
	   public void getEmail(String email) throws InterruptedException {
		   //email_text_box = ExplicitWait.waitForElement(driver, 3,  email_text_box);
		   Thread.sleep(3000);
		   email_text_box.click();
		   
		   RemoteWebDriver remotewebdriver = (RemoteWebDriver) driver;
		   remotewebdriver.executeScript("document.getElementById('userEmail').value='"+email+"';");
	   }
	   
	   public void getNumber(String number) throws InterruptedException {
		   
		   //mobile_number = ExplicitWait.waitForElement(driver, 3,  mobile_number);
		   Thread.sleep(3000);
		   mobile_number.click();

		   RemoteWebDriver remotewebdriver = (RemoteWebDriver) driver;
		   remotewebdriver.executeScript("document.getElementById('userMobile').value='"+number+"';");
	   }
	   
	   public void clickButton() throws InterruptedException {
		  
		   get_contact_details_button.click();
		   Thread.sleep(15000);
		   verify_button.click();
		  
		   
		   
		   }
	   
	  
		}
	
