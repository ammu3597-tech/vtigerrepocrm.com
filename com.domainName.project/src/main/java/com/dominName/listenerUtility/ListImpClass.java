package com.dominName.listenerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Base64;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.google.common.io.Files;

public class ListImpClass implements ITestListener,ISuiteListener{
	
	public void onStart(ISuite suite) {
	
	}
	public void onFinish(ISuite suite) {
		
	}
	public void onTestStart(ITestResult result) {
		
	}
  public void onTestSuccess(ITestResult result) {
		
	}
  public void onTestFailure(ITestResult result) {
	 String testName= result.getMethod().getMethodName();
		TakesScreenshot ts=(TakesScreenshot)BasicClass.sdriver;
		String src=ts.getScreenshotAs(OutputType.BASE64);
		
		
		
	}
  public void onTestFinish(ITestResult result) {
		
	}
}
