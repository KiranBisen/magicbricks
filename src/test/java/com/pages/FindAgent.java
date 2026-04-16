package com.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.ExplicitWait;

public class FindAgent extends BasePage {

	// Finding elements using locators
	@FindBy(xpath = "//a[@class='mb-header__sub__tabs__link js-menu-link'][contains(text(),'Rent')]")
	private WebElement rent_tab;
	
	@FindBy(xpath = "(//a[contains(text(),'Find an Agent')])[2]")
	private WebElement find_agent_tab;
	
	@FindBy(xpath = "//select[@id='cityList']")
	private WebElement location_tab;
	
	@FindBy(xpath = "//select//option[contains(text(),'Surat')]")
	private WebElement location_option;
	
	@FindBy(xpath = "//a[@class = 'prefagent__detlsec__cta prefagent__detlsec__cta--solid'][contains(text(),'Contact Agent')]")
	private WebElement contact_agent_button;
	
	@FindBy(xpath = "//input[@id='username42133895']")
	private WebElement input_name;
	
	@FindBy(xpath = "//input[@id='userEmail42133895']")
	private WebElement input_email;
	
	@FindBy(xpath = "//input[@id='userMobile42133895']")
	private WebElement input_number;
	
	@FindBy(xpath = "//button[@id='contactObjButton']")
	private WebElement get_contact_button;
	
	@FindBy(xpath = "//div//a[@class = 'subBtn btn3'][contains(text() , 'Verify')]")
	private WebElement verify_button;
	
	// Constructor to initialize WebDriver and page elements using PageFactory
	public FindAgent(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void find_agent_tab() throws InterruptedException  {
		
	    //rent_tab = ExplicitWait.waitForElement(driver, 2,  find_agent_tab);
		rent_tab.click();
		
		
		find_agent_tab = ExplicitWait.waitForElement(driver, 4,  find_agent_tab);
		find_agent_tab.click();
	}
	
	public void find_agent() throws InterruptedException {
		
		
		location_tab = ExplicitWait.waitForElement(driver, 3,  location_tab);
		location_tab.click();
		
		location_option = ExplicitWait.waitForElement(driver, 2,  location_option);
		location_option.click();
		location_tab = ExplicitWait.waitForElement(driver, 2,  location_option);
		location_tab.click();
		
		//contact_agent_button = ExplicitWait.waitForElement(driver, 2,  location_option);
		Thread.sleep(2000);
		contact_agent_button.click();
		
	}
	
	public void contactAgent(String name , String email , String number) throws InterruptedException {
		input_name.sendKeys(name);
		input_email.sendKeys(email);
		input_number.sendKeys(number);
		//get_contact_button = ExplicitWait.waitForElement(driver, 15,  location_option);
		Thread.sleep(3000);
		get_contact_button.click();
		
		Thread.sleep(15000);
		verify_button.click();
		
	}
}
