package org.utilities;	

	import com.aventstack.extentreports.*;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class Report {

	    public static ExtentReports extent;

	    public static ExtentReports getInstance() {

	        if (extent == null) {

	            ExtentSparkReporter reporter =
	                new ExtentSparkReporter("reports/ExtentReport.html");

	            reporter.config().setReportName("CRM Automation Report");
	            reporter.config().setDocumentTitle("Test Execution");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);

	            extent.setSystemInfo("Tester", "Gayathri");
	            extent.setSystemInfo("Framework", "Selenium TestNG");
	        }

	        return extent;
	    }
	}



