package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


//Conditional statements - these methods are used to access web elements
//isDisplayed()
//isEnabled()
//isSelected()


public class conditionalMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		Thread.sleep(5000);
		driver.manage().window().maximize();

		//isDisplayed()
//		
//		WebElement Logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
//		System.out.println("Display status of logo :"+ Logo.isDisplayed());
//		
//		boolean Logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
//		System.out.println("Display status of logo :"+ Logo);
		
		//isEnabled()
//		boolean status = driver.findElement(By.xpath("//*[@id='small-search-box-form']//input[@placeholder='Search store']")).isEnabled();
//		System.out.println("Enabled status : "+status);
		
		//isSelected()
		driver.findElement(By.xpath("//*[text()='Log in']")).click();
		Thread.sleep(3000);
		boolean status = driver.findElement(By.xpath("//*[@id='RememberMe']")).isSelected();
		System.out.println("Enabled status : "+status);
		
	}

}
