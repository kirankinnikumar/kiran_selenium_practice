package day32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	//1)Find total number of row in a table
	int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
	System.out.println("total number of row in a table is : "+rows);//7
		
	//2)Find total number of column in a table
	int colms=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
	System.out.println("total number of column in a table is : "+colms);//4
		
	//3)Read data from specific row and column(ex: 5th row and 1st column)
	String bookname =driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
	System.out.println(bookname);

	//4)Read data from all the rows and colums
	/**
	 for(int r=2;r<=rows;r++)
	{
		for(int c=1;c<=colms;c++)
		{
			String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			System.out.print(value+"\t");
		}
		System.out.println();
	}
	**/
	
	//5)Print book name whose author is Mukesh
	/**
	for(int r=2;r<=rows;r++)
	{
		String Authorname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
		if(Authorname.equals("Mukesh"))
		{
			String bkname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
			System.out.println(bkname);
		
		}
	}
	**/
	
	//6)Find total price of all books
	int total=0;
	for(int r=2;r<=rows;r++)
	{
		String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
		total =total+Integer.parseInt(price);//convert the string into a int value
		
	}
	System.out.println("total values is "+total);
	
	
	}

}















