package com.SauceDemo.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.SauceDemo.Page.LoginSauceDemoTest;
import com.Utilites.Helper;

import library.Reusability;

public class SauceDemoTest {
	public WebDriver driver;
	
	@Test
	public void CheckValidUser() throws Exception {
		WebDriver driver=Helper.startBrowser("FF", 
				"https://accounts.saucelabs.com/am/XUI/#login/");
		Thread.sleep(5000);
		
		Reusability.capturesscreenshot(driver, "Step1. Open saucelabs login page");
		LoginSauceDemoTest loginpage =PageFactory.initElements(driver,LoginSauceDemoTest.class );
		loginpage.login_SauceDemo("student", "Password123");
		
		Reusability.capturesscreenshot(driver, "Step2. Login To saucelabs Application");
		driver.quit();
	}

}
