package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//close() - close single browser
//quit() - close multiple browser
public class browseMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(7000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[text()='OrangeHRM, Inc']")).click();//will open new browser window
		Thread.sleep(5000);
		driver.close(); // it's closed the 1st window 2nd window is not closed because driver will have control on 1st window
//		driver.quit(); // it's closed both windows since quit method will close all the windows opened
	}

}
