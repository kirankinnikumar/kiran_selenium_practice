package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		//Login Steps
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

		//Click on PIM option
		driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
		
		//Clicked on the Dropdown
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div/div[2]/i")).click();
		
		/*****************
		 how to access the hidden Web elements in a page
		 1) Method-1
		 
		 press cmd Shift p in ELements tab >> type focus 
		(will get result as "emulate a focused page") >> 
		then select the option then we can able to access the hidden web elements
		
		2) Method-2
		navigate to Event listeners in ELements tab >>
		clear blur function in the list 
		>> it will freeze the screen to get the hidden x-path
		
		3) Method-3
		we can click on the drop-down and navigate to source tab and click function F8 it will freeze the application
		 
		 *******************/
		
		
		//Select Single option
//		driver.findElement(By.xpath("//span[text()='Customer Success Manager']")).click();
		
		//Count the number of options present
		List<WebElement> Options=driver.findElements(By.xpath("//div[@role='listbox']//span"));
		System.out.println("No of options displayed is : "+Options.size());
		
		for(WebElement op:Options) 
		{
			System.out.println(op.getText());
		}
	}

}
