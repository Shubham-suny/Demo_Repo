package com.parabank.qa.pages;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.parabank.qa.base.TestBase;

public class RegisterPage extends TestBase {

	public RegisterPage(WebDriver driver) throws IOException {
		
		PageFactory.initElements(driver, this);
		
		// TODO Auto-generated constructor stub
	
	}
	@FindBy(id="customer.firstName")
	WebElement firstName;
	
	@FindBy(id="customer.lastName")
	WebElement lastName;
	
	@FindBy(id="customer.address.street")
	WebElement street;
	
	@FindBy(id="customer.address.city")
	 WebElement city;
	
	@FindBy(id="customer.address.state")
	 WebElement state;
	
	@FindBy(id="customer.address.zipCode")
	 WebElement zipcode;
	
	@FindBy(id="customer.phoneNumber")
	private WebElement phoneNumber;
	
	@FindBy(id="customer.ssn")
	WebElement ssn;
	
	@FindBy(id="customer.username")
	WebElement username;
	
	@FindBy(id="customer.password")
	WebElement password;
	
	@FindBy(id="repeatedPassword")
	WebElement repeatpassword;
	
	@FindBy(xpath="//input[@value='Register']")
	WebElement register;
	
	@FindBy(xpath="//p[contains(text(),'Your account was created successfully.')]")
	WebElement successMessage;
	
	
	public String createUserAndLogin(String fn, String ln, String st,String ct,String sta,
			String zip,String phn,String ss,String pwd) {
		    //String timestamp = String.valueOf(System.currentTimeMillis());
		    //String username1 = "user" + timestamp + "@example.com";
		    //String password1 = "Pass@123";
		  String uniqueUser = "user" + System.currentTimeMillis();
		  
		  firstName.sendKeys(fn);
		  lastName.sendKeys(ln);
		  street.sendKeys(st);
		  city.sendKeys(ct);
		  state.sendKeys(sta);
		  zipcode.sendKeys(zip);
		  phoneNumber.sendKeys(phn);
		  ssn.sendKeys(ss);
		  username.sendKeys(uniqueUser);
		  password.sendKeys(pwd);
		  repeatpassword.sendKeys(pwd);
		  
		  register.click();
		  return uniqueUser;
		     		
	}
	public void handleRegistrationAlert() {
	    Alert alert = driver.switchTo().alert();
	    alert.accept(); // click OK
	}
	public String getSuccessMessage() {
        return successMessage.getText();
    }
			
}
