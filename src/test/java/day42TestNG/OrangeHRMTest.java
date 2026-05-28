package day42TestNG;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

/*
 1) open application
 2) test logo present
 3) login
 4) close 
 
 */

public class OrangeHRMTest {
	WebDriver driver;
	@Test(priority = 1)
	void openapp() 
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}

	@Test(priority = 2)
	void testLogo() throws InterruptedException 
	{
		Thread.sleep(5000);
		boolean displayedStatus =driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		
		if(displayedStatus==true) {
			System.out.println("logo is displayed");
		}else {
			System.out.println("logo is not displayed");
		}
	}

	@Test(priority = 3)
	void login() 
	{
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		System.out.println("loggedin to the application");
		
	}

	@Test(priority = 4)
	void close() 
	{
		driver.quit();

	}

}
