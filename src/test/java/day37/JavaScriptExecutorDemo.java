package day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/*
 * Java script executor is an interface
 1.Only through JavaScript we can interact with webelement 
 (if we call any click or sendkey methods internally it will execute javaScript to do that action)
 
 2.Some times click and sendkeys methods are not able to execute the javascript 
 so we will get exception like element-intercepted exception due to this we will execute javascript 
 directly by using javascript method
 
 3. this is only for action mentods
 eg: Sendkey & click (but gettext, clear, getindex is not an action menthod) 
 */

public class JavaScriptExecutorDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement NameTxtFld=driver.findElement(By.xpath("//input[@id='name']"));
		
		//Pass the Value into input box -alternate of sendkey()
		JavascriptExecutor js= (JavascriptExecutor)driver;
		//JavascriptExecutor js= driver; //(will use this if driver is initiated ChromeDriver driver = new ChromeDriver();)
		js.executeScript("arguments[0].setAttribute('value','MeKiran')", NameTxtFld);//Sendkey to the textfield
		
		
		//Click on Button by using javascript executor
		WebElement button=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", button);

	}

}
