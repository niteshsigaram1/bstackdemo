package com.stackdemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager 
{
	private static ExtentReports extent;
	public static ExtentReports getReportInstance() 
	{
		ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
		spark.config().setReportName("BStackDemo Automation Report");
        spark.config().setDocumentTitle("Test Execution Results");
        
        extent = new ExtentReports();
        extent.attachReporter(spark);
        
        extent.setSystemInfo("Tester", "Nitesh Sigaram");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Application", "bstackdemo.com");
        
        return extent;
	}
}
