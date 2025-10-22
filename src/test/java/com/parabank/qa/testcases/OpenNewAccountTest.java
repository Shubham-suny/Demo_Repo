package com.parabank.qa.testcases;

import java.io.IOException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.parabank.qa.base.TestBase;
import com.parabank.qa.pages.HomePage;
import com.parabank.qa.pages.LoginPage;
import com.parabank.qa.pages.OpenNewAccount;
import com.parabank.qa.pages.RegisterPage;
import com.parabank.qa.util.TestUtil;
import com.qa.AllureReportListener.AllureListener;

@Listeners({AllureListener.class})      
public class OpenNewAccountTest extends TestBase {

	public OpenNewAccountTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	//RegisterPage registerPage;
	LoginPage loginPage;
	HomePage homepage;
	OpenNewAccount newAccountPage;
	
   // String generatedUser;
    //String defaultPassword;    
    
    
    @BeforeClass
    public void setUp() throws IOException {
		initialization();
		//registerPage = new RegisterPage(driver);
		loginPage = new LoginPage(driver);
		String username = TestUtil.getProperty("username");
		String password = TestUtil.getProperty("password");
				homepage = loginPage.login(username,password);
				newAccountPage = new OpenNewAccount(driver);
		
			
		} 
    @AfterClass
    public void tearDown() {
        driver.quit();
    }

			// TODO Auto-generated catch block
		
		//newAccountPage = new OpenNewAccount(driver);
		
	
    
    @Test
    public void verifyAccountOpening() {
    	newAccountPage.clickOnNewAccount();
    	newAccountPage.clickOnAccountTypeDropDown();     
    	newAccountPage.selectAccountType("SAVINGS");
    	newAccountPage.clickOnOpenAccountButton();
    	newAccountPage.getConfirmationMessage();
    	
    	//String actualmessage = newAccountPage.getConfirmationMessage();	
    	//Assert.assertEquals(actualMessage, "Congratulations, your account is now open.", 
    	//	    "The content of the confirmation message is incorrect.");
    	
    	
    }
}
