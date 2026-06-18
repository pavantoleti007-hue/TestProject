package Testing;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {
	ExtentReports extent;
	ExtentTest test;
	@Test
	public void skipTest() {
		test=extent.createTest("Sample skip test");
		test.skip("Sample skipped test");
	}
	@Test
	public void passTest() {
		test=extent.createTest("Sample pass test");
		test.pass("Test is Passed");
	}
	
	@Test
	public void failTest() {
		test=extent.createTest("Sample fail test");
		test.fail("Test is Failed");
	}
	
	@BeforeSuite
	public void beforeSuite() {
		ExtentSparkReporter reporter=new ExtentSparkReporter("./Reports/Extent-Report.html");
		reporter.config().setReportName("Automation Test Report");
		
		//Attach the report to Extent Reports
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		
		extent.setSystemInfo("Tester","Wipro" );
	}
	
	@AfterTest
	public void aftersuite() {
		extent.flush();
	}
	
}
