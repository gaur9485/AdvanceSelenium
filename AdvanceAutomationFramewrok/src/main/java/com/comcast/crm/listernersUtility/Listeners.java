package com.comcast.crm.listernersUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.genericUtilities.BaseClass;

public class Listeners implements ITestListener, ISuiteListener {
	
	ExtentReports report;
	ExtentTest test;
	
	@Override
	 public void onStart(ISuite suite)
	 {
		Reporter.log("Report Configuration",true);
		
		Date d=new Date();
		String newDate = d.toString().replace(" ", "-").replace(":", "-");
		
		//spark report config.
		  ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report_"+newDate+".html");
		  spark.config().setDocumentTitle("CRM Test Suite Result");
		  spark.config().setReportName("CRM Report");
		  spark.config().setTheme(Theme.STANDARD);
		  
		  //Add Env info and create test
		  
		  report = new ExtentReports();
		  report.attachReporter(spark);
		  report.setSystemInfo("OS", "WINDOWS-10");
		  report.setSystemInfo("BROWSER", "CHROME-143");
	 }
	
	@Override
	 public void onFinish(ISuite suite)
	 {	
		report.flush();
		Reporter.log("Report Backup",true);
	 }
	
	public void onTestStart(ITestResult result)
	{
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO ,"======"+ result.getMethod().getMethodName()+"=== Execution STARTED ===");
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.PASS ,"======"+ result.getMethod().getMethodName()+"=== Execution SUCCESSFUL ===");
	}
	
	public void onTestFailure(ITestResult result)
	{
		String testName = result.getMethod().getMethodName();
		//Reporter.log("=======" + testName + "FAILURE======", true);
		Date d = new Date();
		String newDate = d.toString().replace(" ", "-").replace(":", "-");

		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src, testName + newDate);

		test.log(Status.FAIL, "=======" + testName + "=== Execution FAILED ===");
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.SKIP ,"======"+ result.getMethod().getMethodName()+"=== Execution SKIPPED ===");
	}

}
