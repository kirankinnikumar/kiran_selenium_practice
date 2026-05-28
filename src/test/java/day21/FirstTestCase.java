package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 
 Test case 
 ---------
 1) Launch the browser (chrome)
 2) Open url https://www.lifestylestores.com/in/en or https://www.opencart.com/
 3) Validate the title should be "Your store"
 4) close browser
 
 */

public class FirstTestCase {

	public static void main(String[] args) throws InterruptedException {
//		1) Launch the browser (chrome)
//		ChromeDriver driver = new ChromeDriver();
		WebDriver driver= new ChromeDriver();
		
//		2) Open url https://www.lifestylestores.com/in/en or https://www.opencart.com/
//		driver.get("https://www.opencart.com/");
		driver.get("https://uat1.lifestylestores.com/in/en");
		Thread.sleep(5000);
		
//		3) Validate the title should be "Your store"
		String act_title=driver.getTitle();
		System.out.println(act_title);
		if(act_title.equals("(127) YouTube"))
				{
			System.out.println("validating 1st condition");
		}
//		else if(act_title.equals("OpenCart - Open Source Shopping Cart Solution"))
//		{
//			System.out.println("validating 2nd condition");
//		}
		else {
			System.out.println("test is failed");
		}
//		4) close browser
		driver.quit();
		
	}

}
