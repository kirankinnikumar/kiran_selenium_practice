package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

//Dropdown Box
/**
1)Selecet Dropdown
2)BootStrap Dropdown
3)Hidden Dropdown
**/

/*
How we will find out this is select dropdown or not??
by finding the select element in the HTML we can consider this is a select dropdown
when to go for select class methods?
when we have select tag in the HTML we cannot able to access the elements directly which is there inside select tag
so we will create an object for that select tag and then access the elements inside select tag using inbulit methods like "selectByVisibleText"
*/
public class SelectDropDown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement Selectdrop=driver.findElement(By.xpath("//select[@id='country']")); // write xpath to the select tag and the access by using select inbuilt methods
		Select CountryDropdown=new Select(Selectdrop);
		
		//CountryDropdown.selectByVisibleText("India"); // Select India
		//CountryDropdown.selectByValue("uk");//Select United Kingdom
		//CountryDropdown.selectByIndex(5);//Select Australia
		
		
//		Count the number of Options in a dropdown
		List<WebElement> options=CountryDropdown.getOptions();
		System.out.println(options.size());
		
//		Print the Options available in the dropdown
		for(int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
		}
		
		
		
		//using foreach loop
		for (WebElement op:options)
		{
			System.out.println(op.getText());
		}
		
	}

}
