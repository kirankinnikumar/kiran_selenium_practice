package day36;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenNewTab {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		WebElement RegisterPage=driver.findElement(By.xpath("//a[text()='Register']"));
		Actions act=new Actions(driver);
		
		//Open new RegisterPage tab
		act.keyDown(Keys.COMMAND).click(RegisterPage).keyUp(Keys.COMMAND).perform();
		
		//Switch to RegisterPage
		 List<String> windoeList=new ArrayList(driver.getWindowHandles());
		 
		 //Registration page
		 driver.switchTo().window(windoeList.get(1));
		 driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Kiran");
		 
		 //Switch back to Home page
		 driver.switchTo().window(windoeList.get(0));
		 driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Mine name");

	}

}
