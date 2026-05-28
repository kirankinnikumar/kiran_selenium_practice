package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[@id='APjFqb']")).sendKeys("Selenium");//Search box
		Thread.sleep(5000);
		
		List<WebElement> autoresult=driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		System.out.println(autoresult.size());

		for(int i=0;i<autoresult.size();i++)
		{
			System.out.println(autoresult.get(i).getText());
			if(autoresult.get(i).getText().equals("selenium")) 
			{
				autoresult.get(i).click();
				System.out.println("clicked on Selenium");
				break;
			}
		}
		
	}

}
