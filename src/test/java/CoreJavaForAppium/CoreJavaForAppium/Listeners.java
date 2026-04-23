package CoreJavaForAppium.CoreJavaForAppium;

import java.io.IOException;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import CoreJavaForAppium.utils.ExtentReporterNG;
import io.appium.java_client.AppiumDriver;


public class Listeners extends AppiumUtils implements ITestListener{

	ExtentTest test;
	ExtentReports extent = ExtentReporterNG.getReporterObject();
	
	AppiumDriver driver;
	
	@Override
	public void onTestStart(ITestResult Result) {
		test =extent.createTest(Result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestSuccess(ITestResult Result) {
		test.log(Status.PASS, "Test Passed");
	}
	
	@Override
	public void onTestFailure(ITestResult Result) {
		test.fail(Result.getThrowable());
		try {
			driver = (AppiumDriver) Result.getTestClass().getRealClass().getField("driver").get(Result.getInstance());
		
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		try {
			test.addScreenCaptureFromPath(getScreenshotPath(Result.getMethod().getMethodName(),driver), Result.getMethod().getMethodName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

	
	
}
