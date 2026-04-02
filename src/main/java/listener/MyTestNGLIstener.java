package listener;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.chaintest.plugins.ChainTestListener;

import factory.BrowserFactory;
import helper.Utility;

public class MyTestNGLIstener implements ITestListener
{
	 public void onTestSuccess(ITestResult result) 
	 {	    
		 ChainTestListener.log("LOG:PASS - Test Passed");
		 
	 }
	 public void onTestFailure(ITestResult result) 
	 {
		 ChainTestListener.log("LOG:FAIL - Test Failed "+result.getMethod().getMethodName()+" "+result.getThrowable().getMessage());
		 
		 String screenshot=Utility.captureScreenshot(BrowserFactory.getDriver());
		 
		 ChainTestListener.embed(screenshot, "image/png");
		 
	 }
	 
	 public void onTestSkipped(ITestResult result) 
	 {
		 ChainTestListener.log("LOG:SKIPPED - Test Skipped "+result.getMethod().getMethodName());

	 }

}
