package day28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[text()='OrangeHRM, Inc']")).click();
	
		Set<String> windowids = driver.getWindowHandles();
		System.out.println(windowids);
		
		/**
		//Approach1
		//Converting set collection to list collection to get the individual window I'D
		List<String> windowlist=new ArrayList<String>(windowids);
		
		String ParentId = windowlist.get(0);
		String ChildId = windowlist.get(1);
		
		//Switch to child window
		driver.switchTo().window(ChildId);
		System.out.println(driver.getTitle());
		
		//Switch to parent window
		driver.switchTo().window(ParentId);
		System.out.println(driver.getTitle());
		**/
		
		
		//Approach2
		//When we have multiple windows and need to do some operation on perticular window at this condition we can go for this approach
		for(String winId:windowids)
		{
			String Title = driver.switchTo().window(winId).getTitle();
			if (Title.equals("OrangeHRM")) 
			{
				System.out.println(driver.getCurrentUrl());
			}
				
		}
		
		
	}

}









