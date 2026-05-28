package day27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//Thread.sleep() - this is derived from Java not from selenium web driver
//1)implicit wait - this is derived from selenium web driver
//2)explicit wait/fluent wait - this is derived from selenium web driver
//NoSuchElementException - Element is not present on the page Synchronization
//ElementNotFoundException - Locator is in-correct 

public class sleepCommand {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));

	}

}
