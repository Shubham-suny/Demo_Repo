package com.parabank.qa.testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.parabank.qa.base.TestBase;
import com.parabank.qa.pages.HomePage;
import com.parabank.qa.pages.LoginPage;
import com.parabank.qa.pages.RegisterPage;
import com.parabank.qa.util.TestUtil;
import com.qa.AllureReportListener.AllureListener;

	
@Listeners({AllureListener.class})
public class RegisterLoginTest extends TestBase {
		
		
		RegisterPage registerPage;
		HomePage homepage;
	    LoginPage loginPage;
	    String generatedUser;
	    String defaultPassword;    
  
		public RegisterLoginTest() throws IOException {
			super();  
			// TODO Auto-generated constructor stub
		}
		
		@BeforeClass
		public void setUp() throws IOException {
			initialization();
			registerPage = new RegisterPage(driver);
			loginPage = new LoginPage(driver);
			defaultPassword = prop.getProperty("defaultPassword");
		}
		
		 @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		
	    @Test(priority = 1)
		public void testUserRegistration() throws IOException {
			generatedUser = registerPage.createUserAndLogin("Shubham","sonune","puneroad","Pune","MAH","5646","89764646","4654", defaultPassword);
			TestUtil.setProperty("username", generatedUser);
			TestUtil.setProperty("password", defaultPassword);
			String successMsg = registerPage.getSuccessMessage();
	        Assert.assertTrue(successMsg.contains("Your account was created successfully."),
	                "Account creation message not displayed!");
			}
		
	    @Test(priority = 2, dependsOnMethods = "testUserRegistration")
	    public void testLoginWithNewUser() throws IOException {
	        loginPage.logout();
	        try {
				homepage = loginPage.login(generatedUser, defaultPassword);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login was not successful!");
	        Assert.assertTrue(homepage.isWelcomeMessageDisplayed("Shubham", "sonune"),
	                "Welcome message does not match expected username!");
	    }
		
	}


