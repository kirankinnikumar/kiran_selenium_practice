package day27;

import java.time.Duration;

import org.apache.logging.log4j.util.PropertySource.Util;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 1) Conditional based, it will work more effectively
 2) Finding elements is inclusive (for some conditions)
 3) it will wait for condition to be true, then consider the time
 4) we need to write multiple statements for multiple methods

 Internal Working : 
You define a maximum wait time (e.g., 10 seconds)
Selenium checks the condition every few milliseconds (default ~500ms)
If condition becomes true → proceeds immediately
If not → keeps retrying until timeout
If still not satisfied → throws TimeoutException

 **/

public class ExplicitWaitDemo {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10)); //Declaration
	
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	
	WebElement txtuser = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='Username']")));
	txtuser.sendKeys("Admin");
	
	WebElement txtpassword = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
	txtpassword.sendKeys("admin123");
	
	WebElement SubmitButtom = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	SubmitButtom.click();

	}

}
