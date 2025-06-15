package Selenium.TestComponent;
import org.testng.ITestListener;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Selenium.resources.ExtentReporterNG;

public class listeners extends BaseTest implements ITestListener {
    // Methods go here
	ExtentTest test;
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTets = new ThreadLocal<ExtentTest>();
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTets.set(test);//unique thread idExtentTest
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTets.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		extentTets.get().fail(result.getThrowable());
	    //screenshot attach report
	    
	    try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
					.get(result.getInstance());
		}  catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	    
	    String filePath = null;
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTets.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	    System.out.println("Test Skipped: " + result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
	    System.out.println("Execution Started: " + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
	    extent.flush();
	}

}