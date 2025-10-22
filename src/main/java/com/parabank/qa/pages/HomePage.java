package com.parabank.qa.pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.parabank.qa.base.TestBase;

public class HomePage extends TestBase {

	public HomePage(WebDriver driver) throws IOException {
		PageFactory.initElements(driver, this);
		
		
		// TODO Auto-generated constructor stub
		}
	
	@FindBy(xpath="//div[@id='bodyPanel']//p[@class='smallText']")
	WebElement welcomeMessage;
	
	 public String getWelcomeMessage() {
	        return welcomeMessage.getText();   // e.g. "Welcome shubham123"
	    }
	 /*
	 public boolean verifyWelcomeMessage(String firstName,String lastName) {
		 String expectedText = "Welcome " + firstName + " " + lastName;
		    return getWelcomeMessage().equalsIgnoreCase(expectedText);
	    }
	    */
	 public boolean isWelcomeMessageDisplayed(String firstName, String lastName) {
		    String actualMessage = welcomeMessage.getText().trim();
		    String expectedMessage = "Welcome " + firstName + " " + lastName;
		    return actualMessage.equalsIgnoreCase(expectedMessage);
		}
	
	
	

}
