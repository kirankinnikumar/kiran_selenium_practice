package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//get methods - These methods are used to access web pages
//get(url)
//getTitle()
//getCurrentUrl()
//getPageSource()
//getWindowHandle()
//getWindowHandles()

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		//get(url)- open the url the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		//getTitle()- get the title of the current page
		System.out.println(driver.getTitle()); //OrangeHRM

		//getCurrentUrl()- return url of the page
		System.out.println(driver.getCurrentUrl()); //https://opensource-demo.orangehrmlive.com/web/index.php/auth/login

		//getPageSource()- return the pagesource of the page
		//System.out.println(driver.getPageSource());

		//getWindowHandle()- return curent window id
		String windowid= driver.getWindowHandle();
		System.out.println("Window ID : "+windowid); //Window ID : 05B5AD7BB4761BDA09CED77AA2E7DAC4
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='OrangeHRM, Inc']")).click();//will open new browser window
		Set<String> windowids=driver.getWindowHandles();
		System.out.println(windowids);//[EE9601C91CBE14CFE2FB78DC13ADA0F5, BF29207CF634E71CD5F8D398DA5551E5]
		
		
	}

}
