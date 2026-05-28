package day46TestNgListenersExtentReportGeneration;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
/*
 add deoenency to generate the report using ExtentReport using listener class
ExtentSparkReporter
ExtentReports
ExtentTest
 */

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkReporter; // UI of the report public ExtentReports extent (look and feel of the
												// report, color of the report)
	public ExtentReports extent; // populate common info on the report (ex: Tester Name, browser name,OS name,
									// Project name, module name )
	public ExtentTest test; // creating test case entries in the report and update status of the test
							// methods (updating all the test cases, updating the status passed failed &
							// skipped, taking the screenshot of the failed test case)

	public void onStart(ITestContext context) //Inbuilt method of testing listener class
	{
		sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+ "/reports/myReport.html"); //location of the folder to generate the report, "myReport.html" is the file name with HTML extension 
		
		sparkReporter.config().setDocumentTitle("Automastion report");// Title of the report
		sparkReporter.config().setReportName("Functional testing");// Name of the report
		sparkReporter.config().setTheme(Theme.DARK);//set the theme of the report
		
		
		
		extent=new ExtentReports();
		
		extent.attachReporter(sparkReporter);//attaching the report
		
		// these are the keep and value pair kind of data which is a common data
		// currently we are hardcoded these details in test run the details will update dynamically in the runtime
		extent.setSystemInfo("ComputerName", "localhost");
		extent.setSystemInfo("Environment", "QE");
		extent.setSystemInfo("TesterName","Kiran");
		extent.setSystemInfo("os","macOS");
		extent.setSystemInfo("Browser name","Chrome");
	}

	public void onTestSuccess(ITestResult result)
	{
		test = extent.createTest(result.getName()); // create a new entry in the report
		test.log(Status.PASS, "Test case PASSED is :"+result.getName());// update the status passed,failed, skipped
	}

	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case FAILED is:" + result.getName());
		test.log(Status.FAIL, "Test Case FAILED cause is: " + result.getThrowable());
	}

	public void onTestSkipped(ITestResult result)
	{
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, "Test case SKIPPED is:" + result.getName());
	}

	public void onFinish(ITestContext context) 
	{
		extent.flush();
	}

}
