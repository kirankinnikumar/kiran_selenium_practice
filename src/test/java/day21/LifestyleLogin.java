package day21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LifestyleLogin {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.lifestylestores.com/in/en/");
		System.out.println("Browser launched");
		Thread.sleep(7000);
		driver.findElement(By.xpath("//*[@id='account-actions-signup']")).click();
		System.out.println("clicked on signin button");
		driver.findElement(By.xpath("//input[contains(@placeholder,'Enter your mobile number')]")).sendKeys("8762324438");
		System.out.println("user enters mobile number");
		driver.findElement(By.xpath("//*[@id='signup-form-submit']")).click();
		System.out.println("user clicked on continue button");
//		driver.findElement(By.xpath("//*[@name='otp1']")).sendKeys(OTP);
//		driver.findElement(By.xpath("//*[text()='Account']")).isDisplayed();
	}

}
