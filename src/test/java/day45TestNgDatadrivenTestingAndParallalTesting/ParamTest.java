package day45TestNgDatadrivenTestingAndParallalTesting;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;


/*
using xml file -- parallel testing
parallel testing using xml file : 
step 1) created test case
step 2) create xml file then run test case through xml
step 3) passed browser name, url as parameters from xml file to setup() method
step 4) execute test case on chrome, firefox & Edge (serial execution)
step 5) execute test case on chrome, Edge & Safari ( parallel execution)
 */

/*********** Series Execution of programs ************
 * how to achieve this
 1) add the multiple tests with different name and different drivers to execute the same program with diff browser
 2) Mention the new attribute  (<parameter name="browser" value="chrome"></parameter>)
 
 
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="Suite" >
  
 
  <test thread-count="5" name="chromeTest">
  <parameter name="browser" value="chrome"></parameter>
    <classes>
      <class name="day45TestNg.ParamTest"/>
    </classes>
  </test> <!-- Test -->
  
  
  <test thread-count="5"  name="safariTest">
  <parameter name="browser" value="safari"></parameter>
    <classes>
      <class name="day45TestNg.ParamTest"/>
    </classes>
  </test> <!-- Test -->
  
  
  
</suite> <!-- Suite -->
 
 
 ******************/


/*********** Parallel Testing ************
 * how to achieve this
 1) take a series testing suit 
 2) add new attribute as (parallel="tests") in the suite level
 3) this parallel attribute we can use in test level also when 
 we have multiple classes inside the test ((parallel="classes")) 
 then the classes inside the test will get executed parallel
 4) most of the time we will execute suit as parallel
 5) Need to mention the thread count in suit level also
 * if we are not mentioning the multiple threads we cannot achieve parallel testing (it will become series execution)
 * Because the program will get executed on only one thread at a time
 * if we mention multiple threads then each thread will execute one one programs
 * We can keep up to 5 threads, if we keep more threads then it will consume more memory, performance issues, instability issues, test case will fail frequently
 
 
 <?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="Suite" >
  
 
  <test thread-count="5" name="chromeTest">
  <parameter name="browser" value="chrome"></parameter>
    <classes>
      <class name="day45TestNg.ParamTest"/>
    </classes>
  </test> <!-- Test -->
  
  
  <test thread-count="5"  name="safariTest">
  <parameter name="browser" value="safari"></parameter>
    <classes>
      <class name="day45TestNg.ParamTest"/>
    </classes>
  </test> <!-- Test -->
  
  
  
</suite> <!-- Suite -->
 
 
 ******************/

public class ParamTest {

	WebDriver driver;
	@BeforeClass
	@Parameters({"browser","url"})
	void setup(String br, String url) throws InterruptedException {
		
		switch(br.toLowerCase()) 
		{
		case "chrome":driver=new ChromeDriver();break;
		case "edge":driver=new EdgeDriver();break;
		case "safari":driver=new SafariDriver();break;
		default : System.out.println("Invalid browser");return;
		}
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@Test(priority=1)
	void testLogo() throws InterruptedException {
		driver.navigate().refresh();
//		Thread.sleep(3000);
		boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();

	}

	@Test(priority=2)
	void testTitle() throws InterruptedException {
		
		System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");

	}
	
	@Test(priority=3)
	void testURL() throws InterruptedException {
		
		System.out.println(driver.getCurrentUrl());
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}
	
	 @AfterClass
	void tearDown() {
		driver.close();

	}
}
