package com.test;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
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
import com.pages.BudgetPage;
import com.utils.ExtentReport;
import com.utils.TakeScreenShot;

public class TC_01 extends ExtentReport{
	static BasePage base_page;
	static BudgetPage budget_page;
	Workbook workbook;
	FileInputStream file_input_stream ;
	WebDriver driver;
	TakeScreenShot takescreenshot= new TakeScreenShot();
	String screenshot;
	
	
	@BeforeClass
	@Parameters({ "browser" })
	public void navigate(@Optional("edge") String browser) throws Exception {
		
		driver = DriverSetup.getDriver(browser);
		base_page = new BasePage(driver);
		budget_page = new BudgetPage(driver);
    	driver.navigate().to(base_page.baseURL);
    	screenshot= takescreenshot.takeScreenShot(driver, "BasePage");
    	
    	driver.getTitle();
    	String expected_title = "Real Estate | Property in India | Buy/Sale/Rent Properties | MagicBricks";
    	
    	Assert.assertEquals(driver.getTitle(),expected_title);

	}
	
	@BeforeTest
	public void initializeTestData() throws Exception{
		 file_input_stream = new FileInputStream("C:/Users/kbisen/OneDrive - Capgemini/Magic_Bricks_Data.xlsx/");
		 workbook = WorkbookFactory.create(file_input_stream);
	}

	/*
	 * Created By : Kiran Bisen
	 * Reviewed By : 
	 * Test Scenario : Validating property page when no filter is applied , taking input from exel sheet
	 */

	@Test
	public void test_case_01() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
		
		base_page.chooseLocation();
		takescreenshot.takeScreenShot(driver, "choosing_location");
		Thread.sleep(5000);
		
		budget_page.get_property();
		
		Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);
        driver.switchTo().window(windowList.get(1));
        Thread.sleep(3000);
        
		budget_page.get_property_link();
		takescreenshot.takeScreenShot(driver, "nevigating_to_property");
		Set<String> w_Handles = driver.getWindowHandles();
        List<String> w_List = new ArrayList<>(w_Handles);
        driver.switchTo().window(w_List.get(2));
        
		budget_page.contactAgent();
		

		
		
		//Thread.sleep(2000);
		
		Cell name = workbook.getSheet("Magic_Bricks_Data").getRow(1).getCell(0);
		budget_page.getName(name.toString());
		takescreenshot.takeScreenShot(driver, "entring_name");

		Cell email = workbook.getSheet("Magic_Bricks_Data").getRow(1).getCell(1);
		budget_page.getEmail(email.toString());
		takescreenshot.takeScreenShot(driver, "entering_email");

		
		Cell number = workbook.getSheet("Magic_Bricks_Data").getRow(1).getCell(2);
		budget_page.getNumber(number.toString());
		takescreenshot.takeScreenShot(driver, "entering_number");

		
		budget_page.clickButton();
		takescreenshot.takeScreenShot(driver, "clicking_button");
		
		//ext_test = ext_reports.createTest("Test Case 1","get property page without filters");
		screenshot= takescreenshot.takeScreenShot(driver, "test case 1 executed");
		ext_test.addScreenCaptureFromPath(screenshot);
		driver.close();
		driver.switchTo().window(windowList.get(1));
		driver.close();
		driver.switchTo().window(windowList.get(0 ));
		
		
		DriverSetup.quitDriver(driver);
	}
	
	
	
}
