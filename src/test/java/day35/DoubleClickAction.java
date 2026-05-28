package day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		WebElement field1=driver.findElement(By.xpath("//input[@id='field1']"));
		field1.clear();
		field1.sendKeys("Meghana World");
		WebElement button=driver.findElement(By.xpath("//button[text()='Copy Text']"));
		Actions act=new Actions(driver);
		act.doubleClick(button).build().perform();
		WebElement field2=driver.findElement(By.xpath("//input[@id='field2']"));
		String copied=field2.getAttribute("value");
		
		if(copied.equals("Meghana World")) 
		{
			System.out.println("value copied is correct"+copied);
		}
		else 
		{
			System.out.println("Invalid value is copied");
		}

	}
	
}
