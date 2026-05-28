package day28;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
Navigational commands
1) navigate.to(url)
2) navigate.back()
3) navigate.forward()
4) navugate.refresh()
**/

/**
 driver.get() - Accept the URL is only string format
 driver.navigate().to() - Will accept the URL in string format and Object format 
 1) but both the methods will do same action
 
 ***/
public class NavigationalComands {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		WebDriver driver = new ChromeDriver();
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); 

//		Opening url through navigate.to method by passing URL string
//		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");// Accept the URL in
		
//		Opening url through navigate.to method by passing Object
//		URL myurl = new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		driver.navigate().to(myurl);
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.navigate().to("https://www.lifestylestores.com");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		Thread.sleep(5000);
		driver.navigate().refresh();		
	}

}
