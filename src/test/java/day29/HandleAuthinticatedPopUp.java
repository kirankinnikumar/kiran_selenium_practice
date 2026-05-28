package day29;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAuthinticatedPopUp {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		/**
		 when ever we launch the application some pages will ask for user name and PW to access the page
		 until unless user cannot able to access the page
		 we will handle this kind of page by passing the user name and PW in the URL 
		 */
		
		//driver.get("http://the-internet.herokuapp.com/basic_auth");
		
		//Syntax: 
		//driver.get("http://Username:Password@the-internet.herokuapp.com/basic_auth");
		//Username:Password@
		driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
		

	}

}
