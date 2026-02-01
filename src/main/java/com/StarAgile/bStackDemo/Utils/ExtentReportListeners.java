package com.StarAgile.bStackDemo.Utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportListeners implements ITestListener{

	private static ExtentSparkReporter htmlreport;
	private static ExtentReports report;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	@Override
	public void onStart(ITestContext context)
	{
		htmlreport = new ExtentSparkReporter("bStackExtentReport.html");
		report = new ExtentReports();
		report.attachReporter(htmlreport);
		
		report.setSystemInfo("ProjectName", "bStactDemo ");
		report.setSystemInfo("Machine", "Windows");
		report.setSystemInfo("Company", "Star Agile");
		report.setSystemInfo("User", "Automation user");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("Tool", "Selenium Webdriver");

		// configuration to report
		htmlreport.config().setDocumentTitle("My simple Extent Report");
		htmlreport.config().setReportName("Selenium Report");
		htmlreport.config().setTheme(Theme.STANDARD);
		htmlreport.config().setTimeStampFormat("dd-MM-YYYY");
	}
	@Override
	public void onTestStart(ITestResult result)
	{
		if (report == null) return;
		ExtentTest node = report.createTest(result.getMethod().getMethodName());
		test.set(node);
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{
		 ExtentTest t = test.get();
		    if (t != null) {
		        t.pass("Test Passed");
		    }
	}
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		   ExtentTest t = test.get();
		    if (t != null) {
		        t.fail("Test Failed " + result.getThrowable());
		    }
	}
	
	@Override
	public void onFinish(ITestContext context)
	{
		 if (report != null) {
	            report.flush();
	        }
	}
	
}
