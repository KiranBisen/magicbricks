package com.test;

import java.io.FileInputStream;

import java.util.ArrayList;
import java.util.List;

import java.util.Set;


import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.driverSetup.DriverSetup;
import com.pages.BasePage;

import com.pages.PostProperty;
import com.utils.ExtentReport;
import com.utils.TakeScreenShot;


public class TC_06 extends ExtentReport{
	static BasePage base_page;
	static PostProperty postproperty;
	TakeScreenShot takescreenshot= new TakeScreenShot();
	String screenshot;
	WebDriver driver;
	
	
	@BeforeClass
	@Parameters({ "browser" })
	public void navigate(@Optional("edge") String browser) throws Exception {
		
		driver = DriverSetup.getDriver(browser);
		base_page = new BasePage(driver);
		postproperty = new PostProperty(driver);
    	driver.navigate().to(BasePage.baseURL);


	}
	
	
	/*
	 * Created By : Kiran Bisen
	 * Reviewed By : 
	 * Test Scenario : Validating negative test case
	 */

	@Test
	

	public void test_case_06() throws Exception {
		base_page.chooseLocation();
		postproperty.post_property();
		Set<String> w_Handles3 = driver.getWindowHandles();
        List<String> w_List3 = new ArrayList<>(w_Handles3);
        driver.switchTo().window(w_List3.get(1)); 
        driver.getTitle();
        String expected_title = "Post Free Property Ads | Rent & Sell Property Online";
     	Assert.assertEquals(driver.getTitle(),expected_title);
     	postproperty.post_property_tab();
     	 takescreenshot.takeScreenShot(driver, "selecting_options");
     	 String browserName = driver.getClass().getSimpleName().toLowerCase();
     	 if (browserName.contains("edge")) {
           // If the browser is Edge, click the submit button
            postproperty.submit_button();
            String expected_title1 = "Post Free Property Ads | Rent & Sell Property Online";
         	Assert.assertEquals(driver.getTitle(),expected_title1);
         	ext_test = ext_reports.createTest("Test Case 6","Post Property");
   		    screenshot= takescreenshot.takeScreenShot(driver, "test case 6 executed");
   		    ext_test.addScreenCaptureFromPath(screenshot);
        	driver.close();
        	driver.switchTo().window(w_List3.get(0)); 
        	DriverSetup.quitDriver(driver);
       } else {
           // If the browser is not Edge, close the driver
    	  // ext_test = ext_reports.createTest("Test Case 6","Post Property");
  		    screenshot= takescreenshot.takeScreenShot(driver, "test case 6 executed");
  		    ext_test.addScreenCaptureFromPath(screenshot);
           driver.quit();
       }
     	
     	
		
	}
	
}

