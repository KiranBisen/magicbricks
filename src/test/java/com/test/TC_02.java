package com.test;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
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
import com.pages.BudgetPageWithFilters;
import com.parameter.propertyReader;
import com.utils.ExtentReport;
import com.utils.TakeScreenShot;

public class TC_02 extends ExtentReport{
	static BasePage base_page;
	static BudgetPageWithFilters budget_page_2;
	TakeScreenShot takescreenshot= new TakeScreenShot();
	String screenshot;
	WebDriver driver;
	
	
	@BeforeClass
	@Parameters({ "browser" })
	public void navigate(@Optional("edge") String browser) throws Exception {
		
		driver = DriverSetup.getDriver(browser);
		base_page = new BasePage(driver);
		budget_page_2 = new BudgetPageWithFilters(driver);
    	driver.navigate().to(base_page.baseURL);
	}
	
	

	
	/*
	 * Created By : Kiran Bisen
	 * Reviewed By : 
	 * Test Scenario : Validating budget page when more then one filter are applied , taking input from properties
	 */

	@Test
	
public void test_case_02() throws Exception {
		
		
		base_page.chooseLocation();
		Thread.sleep(2000);
		budget_page_2.clickBudgetTab();
		
		Set<String> w_Handles1 = driver.getWindowHandles();
        List<String> w_List1 = new ArrayList<>(w_Handles1);
        driver.switchTo().window(w_List1.get(1));
        Thread.sleep(2000);
		budget_page_2.selectFilter();
		takescreenshot.takeScreenShot(driver, "selecting filters");
		
		
		Set<String> w_Handles2 = driver.getWindowHandles();
        List<String> w_List2 = new ArrayList<>(w_Handles2);
        driver.switchTo().window(w_List2.get(2));
        Thread.sleep(2000);
		budget_page_2.clickAgentBtn();
        Thread.sleep(2000);
        Properties prop = propertyReader.readPropertiesData();
		budget_page_2.propertyPage(prop.getProperty("name"),prop.getProperty("email"),prop.getProperty("number"));
		takescreenshot.takeScreenShot(driver, "entering data");
		//ext_test = ext_reports.createTest("Test Case 2","get property page with filters");
		screenshot= takescreenshot.takeScreenShot(driver, "test case 2 executed");
		ext_test.addScreenCaptureFromPath(screenshot);
		driver.close();
		driver.switchTo().window(w_List1.get(1));
		driver.close();
		driver.switchTo().window(w_List1.get(0 ));
		
		DriverSetup.quitDriver(driver);
	}
	

}

