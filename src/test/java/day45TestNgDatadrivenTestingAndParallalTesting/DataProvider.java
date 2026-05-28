package day45TestNgDatadrivenTestingAndParallalTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//Parameterization
//1) @DataProvider -- data driven testing
//2) using xml file -- parallel testing
/*
data provider will always return 2 dimensional array which can be in string or object type
 */

public class DataProvider {

	WebDriver driver;
 
	@BeforeClass
	void setup() { 
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	} 
  
	@Test (dataProvider="dp")//assign the data provider name to the test annotation
	void testLogin(String email, String pwd) throws InterruptedException {

		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//*[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(3000);
		boolean status = driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
		if (status == true) {
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			Assert.assertTrue(true);
		}

		else {
			Assert.fail();
		}

	}

	@AfterClass
	void tearDown() {
		driver.close();

	}
	
	@org.testng.annotations.DataProvider (name="dp",indices={0,1}) 
	//when ever we create the DataProvider we should give some name to dataprovider
	//indices is used to mention which data to pick from data provider method, it will work on index values

	Object[][] loginData() {
		
		Object data[][]={
							{"abmegc@gmail.com","test123"},
							{"kumar@gmail.com","test@23"},
							{"Kiron@gmail.com","test103"},
							{"Bigsuvshow@gmail.com","test104"},
							{"Johnsena@gmail.com","test@99"},
				
						};
		return data;
		
	}
	
	
}













