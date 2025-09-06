package com.orangehrm.genericscripts;

import org.testng.ITestContext;
import org.testng.ITestListener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import come.orangehrm.utilities.CaptureDefects;

public class EventListeners implements ITestListener
{
	ExtentSparkReporter reporter;
	ExtentReports reports;
	public void OnStart(ITestContext context)
	{
		reporter = new ExtentSparkReporter("./src/test/resources/ExtendReports/Report1.html");
		reporter.config().setDocumentTitle("OrangeHrmSuite1");
		reporter.config().setReportName("RegressionSuite");
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		System.out.println("The Suite named+ "+context.getName()+" execution is Started");
	}
	
	public void OnFinish(ITestContext context)
	{
		reports.flush();
		System.out.println("The Suite named+ "+context.getName()+" execution is Completed");
	}
	
	public void OnTestStart(ITestContext result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.INFO, result.getName()+ " execution is started");
		System.out.println("The Test named+ "+result.getName()+" execution is Started");
	}
	
	public void OnTestSuccess(ITestContext result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.PASS, result.getName()+ " execution is Passed");
		System.out.println("The Test named+ "+result.getName()+" execution is Successful");
	}
	
	public void OnFailure(ITestContext result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.FAIL, result.getName()+ " execution is failed");
		System.out.println("The Test named+ "+result.getName()+" execution is Failed");
		try
		{
			CaptureDefects.getDefect(result.getName());
		} 
		
		catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public void OnSkipped(ITestContext result)
	{
		ExtentTest test = reports.createTest(result.getName());
		test.log(Status.SKIP, result.getName()+ " execution is skipped");
		System.out.println("The Test named+ "+result.getName()+" execution is Skipped");
	}

}
