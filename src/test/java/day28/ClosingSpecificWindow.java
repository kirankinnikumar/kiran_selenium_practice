package day28;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificWindow {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[text()='OrangeHRM, Inc']")).click();
	
		Set<String> windowids = driver.getWindowHandles();
		System.out.println(windowids);
		
		for(String winId:windowids)
		{
			String Title = driver.switchTo().window(winId).getTitle();
			System.out.println(Title);
			if (Title.equals("OrangeHRM")) 
			{
				driver.close();
				System.out.println("Closed OrangeHRM window");
			}
				
		}	

	}

}










