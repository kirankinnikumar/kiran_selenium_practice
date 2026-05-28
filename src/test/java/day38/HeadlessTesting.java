package day38;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/*
 Running the Program without UI is called headless testing usually all the files which we will run in jenkins
 will run headless which will improve the test run duration
 
  advantages :
1) we can do multiple tasks since execution happened back-end)
2) faster execution
disadvantage :
1) user cannot see the actions on the page
so he cannot understand flow/functionality of the test


This operation can be done by using ChromeOptions

 */
public class HeadlessTesting {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless=new");// Setting the headless mode of executor (before creating the driver we need to create the hedless options)
		
		WebDriver driver= new ChromeDriver(options); // Should pass options as parameter if not then it will work normally
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		String PageName=driver.getTitle();
		
		if(PageName.equals("Automation Testing Practice")) 
		{
			System.out.println("Test pass");
		}
		else {
			System.out.println("Test fail");
		}
		
	}

}
