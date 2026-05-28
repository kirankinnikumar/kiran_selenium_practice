package day46TestNgListenersExtentReportGeneration;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;

/*
1) create test case
2) create listener class
3) create xml file and include both test case & listener class
How to include Listeners in the test run (for 3rd point)
* need to add new tag ie:<listeners> and specify the listener class followed with package name 
* For all the classes there will be only one listener class
* Listener class is a utility file
* if we don't have XML file with listener tag still we can connect the listener class with any test run need to do the below configuration to link the listener class
@Listeners(day46TestNgListenersExtentReportGeneration.myListener.class)
* But the preferred one is the XML test run
*/

/*
2 ways to implement listener class
Method1
class myListner implements ITestListener
{
}

Method2
class myListener extends TestListenerAdapter
{
}

Extend the External 
1) Add 
*/

public class myListener implements ITestListener {

	public void onStart(ITestContext context) {
		System.out.println("Test execution is started......");
	}

	public void onTestStart(ITestResult result) {
		System.out.println("Test started......");
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Test passed......");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("Test failed......");
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("Test skipped......");
	}
	
	public void onFinish(ITestResult result) {
		System.out.println("Test Execution is completed......");
	}

}
