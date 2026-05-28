package day33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		int row=driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
		int col=driver.findElements(By.xpath("//table[@id='productTable']//th")).size();
		
		int PagesNo=driver.findElements(By.xpath("//ul[@id='pagination']/li/a")).size();
		System.out.println("Number of pages present in this table is :"+PagesNo);
		
		for(int p=1;p<=2;p++) 
		{
			if(p>1)
			{
				WebElement pageNo=driver.findElement(By.xpath("//ul[@id='pagination']//*[text()="+p+"]"));
				pageNo.click();
			}
			for(int r=1;r<=row;r++) 
			{
				String ID= driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[1]")).getText();
				String Name= driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[2]")).getText();
				String Price= driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[3]")).getText();
				System.out.println(ID+"\t"+Name+"\t"+Price);
				driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[4]/input")).click();
				Thread.sleep(2000);
			}
		}	

	}

}
