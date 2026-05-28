package day34;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DayPickerDemo2 {

	//convert String month to object month
	static Month convertMonth(String month) 
	{
		HashMap<String, Month> monthmap = new HashMap<String, Month>();
		
		monthmap.put("Jan", Month.JANUARY);
		monthmap.put("Feb", Month.FEBRUARY);
		monthmap.put("Mar", Month.MARCH);
		monthmap.put("Apr", Month.APRIL);
		monthmap.put("May", Month.MAY);
		monthmap.put("Jun", Month.JUNE);
		monthmap.put("Jul", Month.JULY);
		monthmap.put("Aug", Month.AUGUST);
		monthmap.put("Sep", Month.SEPTEMBER);
		monthmap.put("Oct", Month.OCTOBER);
		monthmap.put("Nov", Month.NOVEMBER);
		monthmap.put("Dec", Month.DECEMBER);
		
		Month omonth = monthmap.get(month);
		if(omonth == null) 
		{
			System.out.println("invalid month");
		}
		return omonth;
		
	}
	
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
		//input DOB
		String requiredYear="2030";
		String requiredMonth="Dec";
		String requiredDate="29";
		//open calendar
		driver.findElement(By.xpath("//*[@id='txtDate']")).click();
		
		//Select year
		WebElement YearDropDown=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select SelectdropDown = new Select(YearDropDown);
		SelectdropDown.selectByVisibleText(requiredYear);
		
		
		
	 while(true)
	 {
		//Select Month
		WebElement MonthDrop=driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		Select MonthDropdown= new Select(MonthDrop);
		
		String SelectedMonth=driver.findElement(By.xpath("//select[@aria-label='Select month']//option[@selected='selected']")).getText();
		System.out.println("selected month is "+SelectedMonth);
		
		//Convert display month and expected month to month object 
		Month ExpectedMonth=convertMonth(requiredMonth);
		Month ActualMonth=convertMonth(SelectedMonth);
		
		
		//Compare
		int result=ExpectedMonth.compareTo(ActualMonth);
		System.out.println("rersult Value is"+result);
		
		//0 months are matching 
		//<0 past month
		//>0 future month
		if(result<0) 
		{
			driver.findElement(By.xpath("//span[text()='Prev']")).click();
		}
		else if(result>0) 
		{
			driver.findElement(By.xpath("//span[text()='Next']")).click();
		}
		else 
		{
			break;
		}
	  }
		
	//Select Date
	List<WebElement> Dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td"));
	for(WebElement dt:Dates) 
	{
		if(dt.getText().equals(requiredDate)) 
		{
			dt.click();
		}
		
	}
	
  }
	
}








