package com.parabank.qa.pages;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.parabank.qa.base.TestBase;
import com.parabank.qa.util.TestUtil;

public class OpenNewAccount extends TestBase {
	
	TestUtil testutil;

	public OpenNewAccount(WebDriver driver) throws IOException {
		super();
		PageFactory.initElements(driver, this);
	    testutil = new TestUtil(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//a[contains(text(),'Open New Account')]")
	WebElement openNewAccount;
	
	@FindBy(xpath="//div[@id='openAccountForm']//select[@id='type']")
	WebElement AcountType_drop_down;
	
	@FindBy(xpath="//input[@value='Open New Account']")
	WebElement openNewAccountButton;
	
	@FindBy(xpath="//p[contains(text(),'Congratulations, your account is now open.')]")
	WebElement congratsMessage;
	 
	public void clickOnNewAccount() {
		//testutil.waitForElementToBeClickable(openNewAccount);
		openNewAccount.click();
		
	}
	
	public void clickOnAccountTypeDropDown() {
		AcountType_drop_down.click();
	
	}
	
	public void selectAccountType(String accountType) {
	    Select select = new Select(AcountType_drop_down);
	    //testutil.waitForElementToBeClickable(AcountType_drop_down);
	    select.selectByVisibleText(accountType);
	    openNewAccountButton.click();
	    //return this.selectAccountType(accountType);
	}

	public void clickOnOpenAccountButton() {
        openNewAccountButton.click();
        
    }

	 public String getConfirmationMessage() {
		// 1. Use Explicit Wait to ensure the element is visible (critical step).
		     //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		     //wait.until(ExpectedConditions.visibilityOf(congratsMessage));
		     testutil.waitForElementToBeVisible(congratsMessage);
		    // 2. Get the actual text.
		    String actualMessage = congratsMessage.getText().trim();
		    
		    // 3. Perform the assertion. If it fails, the test stops immediately here.
		    Assert.assertEquals(actualMessage, "Congratulations, your account is now open.", 
		        "Account opening failed: The content of the confirmation message is incorrect.");
		        
		    System.out.println("✅ Account confirmation message verified successfully!");
			return actualMessage;
 }
}

