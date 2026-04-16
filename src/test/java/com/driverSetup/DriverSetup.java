//package com.driverSetup;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.edge.EdgeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class DriverSetup {
//	private static WebDriver driver;
//
//	private DriverSetup() {
//	}
//	
//	public static WebDriver getDriver(String browsername) {
//		if(driver==null) {
//			switch (browsername.toLowerCase()) {
//			case "chrome":
//				WebDriverManager.chromedriver().setup();
//				ChromeOptions chrome_options = new ChromeOptions();
//				chrome_options.addArguments("--disable-popup-blocking");				
//				
//				chrome_options.addArguments("--disable-features=CookiesWithoutSameSiteMustBeSecure,SameSiteByDefaultCookies");
//				driver = new ChromeDriver(chrome_options);
//				break;
//			case "firefox":
//				WebDriverManager.firefoxdriver().setup();
//				FirefoxOptions firefox_options = new FirefoxOptions();
//				firefox_options.addPreference("dom.disable_open_during_load",true);
//				driver = new FirefoxDriver(firefox_options);
//
//				break;
//			
//			case "edge":
//				WebDriverManager.edgedriver().setup();
//				EdgeOptions edge_options = new EdgeOptions();
//				edge_options.addArguments("--disable-popup-blocking");
//				//edge_options.addArguments("--disable-features=CookiesWithoutSameSiteMustBeSecure,SameSiteByDefaultCookies");
//				//edge_options.addArguments("--disable-notifications");
//				 Map<String, Object> prefs = new HashMap<>();
//			        // Disable notifications
//			        prefs.put("profile.default_content_setting_values.notifications", 2);
//
//			        // Set the experimental option
//			        edge_options.setExperimentalOption("prefs", prefs);
//				driver = new EdgeDriver(edge_options);
//				break;
//
//			default:
//				throw new IllegalArgumentException("Unsupported Browser");
//			}
//		}
//		driver.manage().window().maximize();
//		return driver;
//
//	} 
//	
//	public static void quitDriver() {
//		if(driver != null) {
//			driver.quit();
//			driver = null;
//		}
//	}
//}

package com.driverSetup;
 
import java.util.HashMap;
import java.util.Map;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import io.github.bonigarcia.wdm.WebDriverManager;
 
public class DriverSetup {
 
		public static WebDriver getDriver(String browsername) {
			WebDriver driver;
 
				switch (browsername.toLowerCase()) {
				case "chrome":
					WebDriverManager.chromedriver().setup();
					ChromeOptions chrome_options = new ChromeOptions();
					chrome_options.addArguments("--disable-popup-blocking");
					Map<String, Object> prefs = new HashMap<>();
					prefs.put("profile.default_content_setting_values.notifications", 2);
					ChromeOptions chromeOptions = new ChromeOptions();
					chromeOptions.setExperimentalOption("prefs", prefs);
					driver = new ChromeDriver(chrome_options);
					break;
				case "firefox":
					WebDriverManager.firefoxdriver().setup();
					FirefoxOptions firefox_options = new FirefoxOptions();
					firefox_options.addPreference("dom.disable_open_during_load",true);
					FirefoxProfile profile = new FirefoxProfile();
					profile.setPreference("dom.webnotifications.enabled", false);
					FirefoxOptions firefoxOptions = new FirefoxOptions();
					firefoxOptions.setProfile(profile);
					driver = new FirefoxDriver(firefox_options);
 
					break;
				case "edge":
					WebDriverManager.edgedriver().setup();
					EdgeOptions edge_options = new EdgeOptions();
					edge_options.addArguments("--disable-popup-blocking");
					Map<String,Object> prefs1 = new HashMap<>();
					prefs1.put("profile.default_content_setting_value.notifications", 2);
					edge_options.setExperimentalOption("prefs", prefs1);
					driver = new EdgeDriver(edge_options);
					break;
 
				default:
					throw new IllegalArgumentException("Unsupported Browser");
				}
			driver.manage().window().maximize();
			return driver;
 
		} 
		public static void quitDriver(WebDriver driver) {
			if(driver != null) {
				driver.quit();
				driver = null;
			}
		}
}