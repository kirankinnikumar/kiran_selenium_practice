package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * BootStrapDropdown or multiselect dropdown
 * this dropdown is not as like select dropdown, here we will not have select tag, we can directly access the checkbox
 */
public class BootStrapDropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		
		//Open dropdown option
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		
		//1) Select single option
		driver.findElement(By.xpath("//input[@value='csharp']")).click();
		
		//2) Capture all the options and find out size
		List<WebElement> Options=driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//input/.."));
//		List<WebElement> Options=driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//input/ancestor::li//label"));
		System.out.println("No of options present: "+Options.size());
		
		//3)Print options from dropdown
		for(int i=0;i<Options.size();i++)
		{
			System.out.println("Option is "+ Options.get(i).getText());
		}
		//4)Select multiple options in a dropdown
		for(WebElement op :Options) 
		{
			if(op.getText().equals("Java")||op.getText().equals("Python")||op.getText().equals("Oracle"))
			{
				op.click();
			}
		}
//		driver.quit();
		
		
	}

}
