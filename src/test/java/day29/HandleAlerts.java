package day29;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();

		//1)Normal alert with OK button 
		//(alert is not a web element it cannot be access by inspect 
		//& once the alert came we cannot able to access any element in the page)
		/**
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Thread.sleep(5000);
		//driver.switchTo().alert().accept(); //will switch to alert and close the alert
		Alert myalert=driver.switchTo().alert(); //when we want to do multiple actions will save to variable and do actions
		System.out.println(myalert.getText());
		myalert.accept();
		**/
		
		//2) Confirmation Alert - OK & Cancel button
		/**
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(5000);
		//driver.switchTo().alert().accept(); //close the alert using OK button
		driver.switchTo().alert().dismiss();//close the alert using Cancel button
		**/
		
		//3) Prompt alert -Input box
		driver.findElement(By.xpath("//*[text()='Click for JS Prompt']")).click();
		Alert myalert=driver.switchTo().alert();
		myalert.sendKeys("Welcome");
		myalert.accept();
	}

}
