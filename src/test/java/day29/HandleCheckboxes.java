package day29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) Select check box
		//driver.findElement(By.xpath("//*[@id='sunday']")).click();
		
		//2) Select all check boxes
		List <WebElement> checkboxes = driver.findElements(By.xpath("//*[@class='form-check-input' and @type='checkbox']"));
		/**
		for(int i=0;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}
		**/
		
		/**
		//Using for each loop
		for (WebElement Checkbox:checkboxes)
		{
			Checkbox.click();
		}
		**/

		//3) Select last 3 checkbox
		//total no of checkbox-how many check box want to select = starting index
		//7-3=4
		/**
		for(int i=4;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}
		**/
		
		//4)Select first 3 check box
		/**
		for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}
		**/
		
		//5) unselect the checkboxes which is selected
		for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();	
		}
		
		Thread.sleep(5000);
		for(int i=0;i<checkboxes.size();i++)
		{
			if(checkboxes.get(i).isSelected()) 
			{
				checkboxes.get(i).click();
			}
		}

	}

}






