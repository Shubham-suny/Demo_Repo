package com.qa.AllureReportListener;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.parabank.qa.base.TestBase;

public class AllureListener extends TestBase implements ITestListener {
	public AllureListener() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
    public void onTestFailure(ITestResult result) {
        takeScreenshot(); // Capture screenshot when test fails
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        takeScreenshot(); // Optional
    }

    // Optional: for passed tests too
    @Override
    public void onTestSuccess(ITestResult result) {
         takeScreenshot();
    }

    @Override
    public void onStart(ITestContext context) {}
    @Override
    public void onFinish(ITestContext context) {}
    @Override
    public void onTestStart(ITestResult result) {}
}
	 
	


