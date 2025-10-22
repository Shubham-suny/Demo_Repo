package com.parabank.qa.pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.parabank.qa.base.TestBase;

public class LoginPage extends TestBase {
	
	public LoginPage(WebDriver driver) throws IOException {
		
		PageFactory.initElements(driver, this);
		
		// TODO Auto-generated constructor stub
	}

	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement loginBtn;
	
	@FindBy(xpath="//a[contains(text(),'Register')]")
	WebElement registerBtn; 
	
	@FindBy(xpath="//div[@id='showOverview']/h1[@class='title']")
	WebElement ShowOverview;
	
	@FindBy(xpath="//a[contains(text(),'Log Out')]")
	WebElement logout;
	
	public HomePage login(String uname, String pwd) throws IOException {
	    username.clear();
	    username.sendKeys(uname);
	    password.clear();
	    password.sendKeys(pwd);
	    loginBtn.click();
	    return new HomePage(driver);   // after login, land on HomePage
	}

	
	//public void register() {
		//registerBtn.click();
	//}
		public  boolean isLoginSuccessful() {   
			 return ShowOverview.isDisplayed(); 
		}
		
		 public void logout() {
		        logout.click();
		    }
		 
		 }
	
	

