package day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/*
 Mouse actions
 
Mouse hover --> moveToElement() method to perform mouse over 
right click --> contextClick() method to perform right click
double click --> doubleClick()
drag and drop --> dragAndDrop()


Actions - pre defined class provided inselenium
build() - create an action perform() - complete an action

 */
public class MouseHourAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		
		WebElement desktop=driver.findElement(By.xpath("//*[@id='menu']//a[text()='Desktops']"));
		WebElement mac=driver.findElement(By.xpath("//a[text()='Mac (1)']"));
		Actions act=new Actions(driver);
		Thread.sleep(3000);
		act.moveToElement(desktop).moveToElement(mac).click().build().perform();
		/*
		 * MoveToElement method will move the cursor to the desired elements
		 * build and perform methods are mandatory build will create the action and perform will complete the action
		 */
		
	}

}
