package com.SauceDemo.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginSauceDemoTest {
	WebDriver driver;
	//Constructor
	public LoginSauceDemoTest(WebDriver driver) {
		this.driver=driver;	
	}
	@FindBy(xpath ="//input[@id='idToken1']")
	WebElement email;
	
	@FindBy(name ="callback_1")
	WebElement password;
	
	@FindBy(id ="loginButton_0")
	WebElement loginbtn;
	
	//Method
	public void login_SauceDemo(String uname,String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}
}
