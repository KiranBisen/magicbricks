package com.test;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import java.util.Set;


import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;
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
import com.parameter.jsonReader;
import com.utils.ExtentReport;
import com.utils.TakeScreenShot;

public class TC_03 extends ExtentReport{
	static BasePage base_page;
	static FindAgent findagent;
	
	TakeScreenShot takescreenshot= new TakeScreenShot();
	String screenshot;
	WebDriver driver;
	
	
	@BeforeClass
	@Parameters({ "browser" })
	public void navigate(@Optional("edge") String browser) throws Exception {
		
		driver = DriverSetup.getDriver(browser);
		base_page = new BasePage(driver);
		findagent = new FindAgent(driver);
		
    	driver.navigate().to(BasePage.baseURL);

	}
	
	/*
	 * Created By : Kiran Bisen
	 * Reviewed By : 
	 * Test Scenario : Validating find agent tab , inputing data using json file
	 */
	@Test
	

	public void test_case_03() throws Exception {
		base_page.chooseLocation();
		Thread.sleep(2000);
		findagent.find_agent_tab();
		Set<String> w_Handles4 = driver.getWindowHandles();
        List<String> w_List4 = new ArrayList<>(w_Handles4);
        driver.switchTo().window(w_List4.get(1)); 
		findagent.find_agent();
		takescreenshot.takeScreenShot(driver, "finding_agent");
		Thread.sleep(2000);
		JSONObject jobj = jsonReader.jsonData();
		findagent.contactAgent(jobj.get("name").toString(), jobj.get("email").toString(), jobj.get("number").toString());
		takescreenshot.takeScreenShot(driver, "entering_data");
		//findagent.contactAgent();
		//ext_test = ext_reports.createTest("Test Case 3","Find Agent");
		screenshot= takescreenshot.takeScreenShot(driver, "test case 3 executed");
		ext_test.addScreenCaptureFromPath(screenshot);
		Thread.sleep(2000);
		driver.close();
		driver.switchTo().window(w_List4.get(0)); 
			
		DriverSetup.quitDriver(driver);
	}

}

