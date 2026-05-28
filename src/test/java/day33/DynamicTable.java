package day33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTable {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://demo.opencart.com/admin/index.php");
		driver.manage().window().maximize();
		driver.navigate().refresh();
		Thread.sleep(4000);
		
		WebElement Username=driver.findElement(By.xpath("//input[@name='username']"));
		Username.clear();
		Username.sendKeys("demo");
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.clear();
		password.sendKeys("demo");
		
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(4000);
		driver.navigate().refresh();
		Thread.sleep(6000);
		driver.findElement(By.xpath("//li[@id='menu-customer']/a")).click();//Customer main menu
		driver.findElement(By.xpath("//ul[@id='collapse-5']//a[contains(text(), 'Customers')]")).click();//Customer sub menu
		
		//Showing 1 to 10 of 12681 (1269 Pages)
		
		String Text=driver.findElement(By.xpath("//div[contains(text(), 'Pages')]")).getText();
		int total_page=Integer.parseInt(Text.substring(Text.indexOf("(")+1, Text.indexOf("Page")-1));
	
		System.out.println("Printing the page count with substring with start and end index : "+total_page);
		
		for(int p=1;p<5;p++)
		{
			if(p>1) 
			{
				WebElement active_page=driver.findElement(By.xpath("//ul[@class=\"pagination\"]//*[text()="+p+"]"));
				active_page.click();
				Thread.sleep(4000);
			}
			
			int numberofRows=driver.findElements(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody//tr")).size();
			
			for(int r=1;r<numberofRows;r++)
			{
				String CustomerName=driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody/tr["+r+"]/td[2]")).getText();
				String E_mail=driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody/tr["+r+"]/td[3]")).getText();
				String DateAdded=driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]//tbody/tr["+r+"]/td[5]")).getText();
				System.out.println(CustomerName+"\t"+E_mail+"\t"+DateAdded);
			}
			
		}
		

	}

}







