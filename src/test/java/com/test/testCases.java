package com.test;


import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.poi.ss.usermodel.Cell;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.driverSetup.DriverSetup;
import com.google.gson.stream.JsonReader;
import com.pages.BasePage;
import com.pages.BudgetPage;
import com.pages.BudgetPageWithFilters;
import com.pages.PostProperty;
import com.pages.FindAgent;
import com.pages.HomeInterior;
import com.parameter.jsonReader;
import com.parameter.propertyReader;
import com.utils.ExplicitWait;

public class testCases {
	//WebDriver driver = new ChromeDriver();
	//private static WebDriver driver;
	static BasePage base_page;
	static BudgetPage budget_page;
	static BudgetPageWithFilters budget_page_2;
	static PostProperty postproperty;
	static FindAgent findagent;
	static HomeInterior homeinterior;
	//static jsonReader jsonreader;
    
	
	Workbook workbook;
	FileInputStream file_input_stream ;
	WebDriver driver;
	@BeforeClass
	public void navigate() {
		
		driver = DriverSetup.getDriver("edge");
		base_page = new BasePage(driver);
		budget_page = new BudgetPage(driver);
		budget_page_2 = new BudgetPageWithFilters(driver);
		postproperty = new PostProperty(driver);
		findagent = new FindAgent(driver);
		homeinterior = new HomeInterior(driver);
    	driver.navigate().to(base_page.baseURL);
    	String expected_title = "Real Estate | Property in India | Buy/Sale/Rent Properties | MagicBricks";
    	Assert.assertEquals(driver.getTitle(),expected_title);
    	
//		driver.manage().window().maximize();
	}
	
	@BeforeTest
	public void initializeTestData() throws Exception{
		 file_input_stream = new FileInputStream("C:/Users/kbisen/OneDrive - Capgemini/Magic_Bricks_Data.xlsx/");
		 workbook = WorkbookFactory.create(file_input_stream);
	}
	
	@Test(priority = 1)
	public void base_page() throws InterruptedException {
		 base_page.chooseLocation();
	}
	
	/*
	 * Test Case 01
	 */

	@Test(enabled = false)
	public void test_case_01() throws InterruptedException {
		Thread.sleep(5000);
		budget_page.get_property();
		Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);
        driver.switchTo().window(windowList.get(1));
        System.out.println("Title of second window: " + driver.getTitle());
		budget_page.get_property_link();
		driver.getTitle();
		String expected_title = "Rent 1 BHK Flat/Apartment in Jal Vayu Vihar Kalyan Nagar, Bangalore - 160 Sq-ft";
    	Assert.assertEquals(driver.getTitle(),expected_title);
		
		Set<String> w_Handles = driver.getWindowHandles();
        List<String> w_List = new ArrayList<>(w_Handles);
        driver.switchTo().window(w_List.get(2));
        System.out.println("Title of second window: " + driver.getTitle());
		budget_page.contactAgent();
		
		
		//Thread.sleep(2000);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
		Cell name = workbook.getSheet("Magic_Bricks_Data").getRow(1).getCell(0);
		budget_page.getName(name.toString());
	
		Cell email = workbook.getSheet("Magic_Bricks_Data").getRow(1).getCell(1);
		budget_page.getEmail(email.toString());
		
		Cell number = workbook.getSheet("Magic_Bricks_Data").getRow(1).getCell(2);
		budget_page.getNumber(number.toString());
		
		budget_page.clickButton();
		driver.close();
		driver.switchTo().window(windowList.get(1));
		driver.close();
		driver.switchTo().window(windowList.get(0 ));
		
	
	
	}
	
	
	
		/*
		 * Test Case 02
		 */
	@Test(enabled = false)
	public void test_case_02() throws InterruptedException, IOException {
		
		
		
		budget_page_2.clickBudgetTab();
		
		Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);
        driver.switchTo().window(windowList.get(1));
        Thread.sleep(2000);
		budget_page_2.selectFilter();
		
		
		Set<String> w_Handles = driver.getWindowHandles();
        List<String> w_List = new ArrayList<>(w_Handles);
        driver.switchTo().window(w_List.get(2));
        Thread.sleep(2000);
		budget_page_2.clickAgentBtn();
        Thread.sleep(2000);
        Properties prop = propertyReader.readPropertiesData();
		budget_page_2.propertyPage(prop.getProperty("name"),prop.getProperty("email"),prop.getProperty("number"));
		
		driver.close();
		driver.switchTo().window(windowList.get(1));
		driver.close();
		driver.switchTo().window(windowList.get(0 ));
		//budget_page_2.propertyPage();
		
	}
	
	
	/*
	 * Test Case 03
	 */
		
	@Test(enabled = false)
	public void test_case_03() throws InterruptedException {
		postproperty.post_property();
		Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);
        driver.switchTo().window(windowList.get(1)); 
        driver.getTitle();
        String expected_title = "Post Free Property Ads | Rent & Sell Property Online";
     	Assert.assertEquals(driver.getTitle(),expected_title);
     	postproperty.post_property_tab();
     	String expected_title1 = "Post Free Property Ads | Rent & Sell Property Online";
      	Assert.assertEquals(driver.getTitle(),expected_title1);
    	driver.close();
//     	driver.switchTo().window(windowList.get(0)); 
     	
		
	}
	
	
	/*
	 * Test Case 04
	 */
	@Test(enabled = false)
	public void test_case_04() throws InterruptedException, IOException, ParseException {
		Thread.sleep(2000);
		findagent.find_agent_tab();
		Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);
        driver.switchTo().window(windowList.get(1));
		findagent.find_agent();

		Thread.sleep(2000);
	//	findagent.contactAgent();
		Thread.sleep(2000);
		driver.close();
		
		
	}
	
	/*
	 * Test Case 05
	 */
	@Test(priority = 2)
	public void test_case_05() throws InterruptedException {
		homeinterior.propertyService();
		
		Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);
        driver.switchTo().window(windowList.get(1));
        
        Thread.sleep(2000);
        homeinterior.homeInterior();
       

		Set<String> w_Handles = driver.getWindowHandles();
        List<String> w_List = new ArrayList<>(w_Handles);
        driver.switchTo().window(w_List.get(2));
        
        Thread.sleep(2000);
        homeinterior.calculate();
        
        Thread.sleep(2000);
        homeinterior.bhk();
        
	}
//	
//	@AfterClass
//	public void tearDown() {
//		driver.quit();
//	}
}
