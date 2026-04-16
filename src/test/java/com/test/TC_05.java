package com.test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.driverSetup.DriverSetup;
import com.google.gson.stream.JsonReader;
import com.pages.BasePage;

import com.pages.FindAgent;
import com.pages.HomeInterior;
import com.parameter.jsonReader;
import com.utils.ExplicitWait;
import com.utils.ExtentReport;
import com.utils.TakeScreenShot;

public class TC_05 extends ExtentReport{
	static BasePage base_page;
	static HomeInterior homeinterior;
	
	TakeScreenShot takescreenshot= new TakeScreenShot();
	String screenshot;
	WebDriver driver;
	
	
	
	@BeforeClass
	@Parameters({ "browser" })
	public void navigate(@Optional("edge") String browser) throws Exception {
		
		driver = DriverSetup.getDriver(browser);
		base_page = new BasePage(driver);
		homeinterior = new HomeInterior(driver);
		
    	driver.navigate().to(BasePage.baseURL);
    	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//    	driver.getTitle();
//    	String expected_title = "Real Estate | Property in India | Buy/Sale/Rent Properties | MagicBricks";
//    	Assert.assertEquals(driver.getTitle(),expected_title);

	}
	
	
	
	/*
	 * Created By : Kiran Bisen
	 * Reviewed By : 
	 * Test Scenario : Validating home interior tab
	 */
	
		
	@Test
	public void test_case_05() throws Exception {
		base_page.chooseLocation();
		homeinterior.propertyService();
		takescreenshot.takeScreenShot(driver, "clicking_property_services");
		Set<String> w_Handles5 = driver.getWindowHandles();
        List<String> w_List5 = new ArrayList<>(w_Handles5);
        driver.switchTo().window(w_List5.get(1)); 
        
        Thread.sleep(2000);
        homeinterior.homeInterior();
        takescreenshot.takeScreenShot(driver, "selecting_homeInterior");

        Set<String> w_Handles6 = driver.getWindowHandles();
        List<String> w_List6 = new ArrayList<>(w_Handles6);
        driver.switchTo().window(w_List6.get(2)); 
        
        Thread.sleep(2000);
        homeinterior.calculate();
        
        Thread.sleep(2000);
        homeinterior.bhk();
        takescreenshot.takeScreenShot(driver, "entering_details");
        //ext_test = ext_reports.createTest("Test Case 5","Property Services - Home Interior");
		screenshot= takescreenshot.takeScreenShot(driver, "test case 5 executed");
		ext_test.addScreenCaptureFromPath(screenshot);
        driver.close();
        DriverSetup.quitDriver(driver);
	}
	
	
}

