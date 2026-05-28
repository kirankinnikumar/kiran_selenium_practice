package day30;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentDay30 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		WebElement frame5=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.switchTo().frame(frame5);
		driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Rockey Bhay");
		driver.findElement(By.xpath("//*[text()='https://a9t9.com']")).click();
		Thread.sleep(5000);
		WebElement logo=driver.findElement(By.xpath("//*[@id='header']//Img[@class='responsive-img']"));
		System.out.println(logo.getText());

	}

}
