package day47TestNgPageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {

	WebDriver driver;
	@BeforeClass
	void setUp() 
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	
	@Test
	void testLogin() 
	{
		LoginPage2 LP = new LoginPage2(driver);
		LP.setUserName("Admin");
		LP.setpassword("admin123");
		LP.clickLogin();
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
			
	}
	
	@AfterClass
	void teardown()
	{
		driver.quit();
		
	}
}
