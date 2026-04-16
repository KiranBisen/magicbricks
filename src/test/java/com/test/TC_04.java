package com.test;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.driverSetup.DriverSetup;
import com.pages.BasePage;
import com.pages.BudgetPageWithFilters;
import com.pages.ShareRequirement;
import com.parameter.propertyReader;
import com.utils.ExtentReport;
import com.utils.TakeScreenShot;

public class TC_04 extends ExtentReport {
	static BasePage base_page;
	static ShareRequirement sharerequirement;
	TakeScreenShot takescreenshot= new TakeScreenShot();
	String screenshot;
	WebDriver driver;
	
	
	@BeforeClass
	@Parameters({ "browser" })
	public void navigate(@Optional("edge") String browser) throws Exception {
		
		driver = DriverSetup.getDriver(browser);
		base_page = new BasePage(driver);
		sharerequirement = new ShareRequirement(driver);
    	driver.navigate().to(base_page.baseURL);
	}
	
	
	/*
	 * Created By : Kiran Bisen
	 * Reviewed By : 
	 * Test Scenario : Validating share requirement tab
	 */

	@Test
	
public void test_case_04() throws Exception {
		base_page.chooseLocation();
		sharerequirement.clickShareRequirement();
		
		Set<String> w_Handles7 = driver.getWindowHandles();
        List<String> w_List7 = new ArrayList<>(w_Handles7);
        driver.switchTo().window(w_List7.get(1)); 
        Thread.sleep(3000);
        sharerequirement.enterDetails();
        takescreenshot.takeScreenShot(driver, "entering_details");
        //ext_test = ext_reports.createTest("Test Case 4","Share Requirements");
		screenshot= takescreenshot.takeScreenShot(driver, "test case 4 executed");
		ext_test.addScreenCaptureFromPath(screenshot);
		DriverSetup.quitDriver(driver);
}
}
