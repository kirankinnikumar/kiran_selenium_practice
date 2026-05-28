package day39;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/****
1. We cannot able to access the SVG tag as similar to the other tags in order to access that tag we 
 need to follow the below syntax in xpath
2. //*[name()='svg'] should mention this after the xpath to find the specific element of svg tag
****/
		
public class SvgTag {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//*[@placeholder='Password']")).sendKeys("admin123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//*[@class='oxd-main-menu-item'])[4]//*[name()='svg']")).click();
		

	}

}
