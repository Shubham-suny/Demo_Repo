package com.parabank.qa.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestUtil {
	
	 private WebDriver driver;
	 private WebDriverWait wait;
	 
	public static long PAGE_LOAD_TIMEOUT = 20;
	public static long IMPLICIT_WAIT =10;
	
	public TestUtil(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	public void waitForElementToBeVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }
	
	 public void waitForElementToBeClickable(WebElement element) {
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	 
	 public void waitForTextToBePresent(WebElement element, String text) {
	        wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	    }
	
	 private static final String FILE_PATH = "src/test/resources/TestData.properties";

	    public static void setProperty(String key, String value) throws IOException {
	        Properties prop = new Properties();
	        File file = new File(FILE_PATH);

	        if (file.exists()) {
	            FileInputStream in = new FileInputStream(file);
	            prop.load(in);
	            in.close();
	        }

	        prop.setProperty(key, value);
	        FileOutputStream out = new FileOutputStream(file);
	        prop.store(out, "Updated test data");
	        out.close();
	    }

	    public static String getProperty(String key) throws IOException {
	        Properties prop = new Properties();
	        FileInputStream in = new FileInputStream(FILE_PATH);
	        prop.load(in);
	        in.close();
	        return prop.getProperty(key);
	    }
	}
	
	


