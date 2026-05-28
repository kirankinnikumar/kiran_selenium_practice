package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*******  implicit wait - this is derived from selenium web driver
 * Wait for a certain amount of time while trying to find an element before throwing an exception.
 * Implicit wait is a global waiting mechanism that applies to all element searches in your test.
 * But it is triggered only during element locating, It does not apply to all statements in a method

declaration :
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10))
value 10 is in seconds

Advantages :
1) Single time/one statement
2) It will not wait for maximum time if the element is available
3) Applicable for all elements which is trying to locate from the WebDriver  
4) Easy to use

Disadvantage :
1) if the time is not sufficient then you will get exception
2) Can slow down tests if over used
3) Difficult to debug timing issues
4) Not suitable for dynamic conditions

********/

public class ImplicitwaitDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@placeholder='Username']")).sendKeys("Kiran");
//		Thread.sleep(5000);
		driver.quit();

	}

}
