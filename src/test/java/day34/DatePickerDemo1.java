package day34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 {

	//Select month and year
	static void SelectMonthYear(WebDriver driver,String Month,String Year)
	{
		while(true) 
		{
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();//getting actual month
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();//getting actual year
					
			if(currentMonth.equals(Month) && currentYear.equals(Year))
			{
				System.out.println("Clicked on month :"+Month);
				System.out.println("Clicked on year :"+Year);
				break;
			}
			driver.findElement(By.xpath("//span[text()='Next']")).click();//click on the forward button
//			driver.findElement(By.xpath("//span[text()='Prev']")).click();//click on the previous button
					
		}
	}
	
	//select the date
	static void SelectDate(WebDriver driver,String Date)
	{
			List<WebElement> alldates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				
			for(WebElement dt:alldates)
			{
				if(dt.getText().equals(Date)) 
				{
					dt.click();
					System.out.println("clicked on date :"+dt.getText());
					break;
				}
			}
	}
			
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//Switch to frame
		driver.switchTo().frame(0);
		
		//Method1 using sendkeys()
//		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("12/04/2024");
		
		//Method2 using data picker
		//Expected date
		String Date="29";
		String Month="December";
		String Year="2025";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();//opens date picker
		
		SelectMonthYear(driver,Month,Year);
		SelectDate(driver,Date);
		
	}

}






















