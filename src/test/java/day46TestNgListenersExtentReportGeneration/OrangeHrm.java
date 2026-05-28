package day46TestNgListenersExtentReportGeneration;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.AssertJUnit;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
In TestNg Test case can be Passed, Failed, Skipped 


Post actions(Generate the report,Take SCreenshot)
Listeners
ITest Listener is a default interface exist in TestNg
We need to create new Listener class which will implement the ITest Interface


======================================================================
1) create test case
2) create listener class
3) create xml file and include both test case & listener class
*/

// if we don't have XML file with listener tag still we can connect the listener class with any test run need to do the below configuration to link the listener class
//@Listeners(day46TestNgListenersExtentReportGeneration.myListener.class)
public class OrangeHrm {

	
	WebDriver driver;
	
	
	@BeforeMethod
	@BeforeClass
	void setUp() throws InterruptedException {
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://uat1.lifestylestores.com/in/en/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}
	
	@Test (priority=1)
	void testLogo() {
		boolean status=driver.findElement(By.xpath("//*[@id='page-header']/a[@aria-label='lifestyle']")).isDisplayed();
		AssertJUnit.assertEquals(status, true);
	}
	
	@Test (priority=2)
	void testAppURL() {
		
		AssertJUnit.assertEquals(driver.getCurrentUrl(),"https://uat1.lifestylestores.com" );
		
	}
	
	@Test (priority=3, dependsOnMethods={"testAppURL"})
	void testPageTitle() {

		AssertJUnit.assertEquals(driver.getTitle(),"Men | Topssz");
		
	}
	
	
	@AfterMethod
	@AfterClass
	void tearDown() {
		driver.quit();
	}
	
	
}
