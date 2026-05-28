package day41;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/*	Reading data from Excel and perform operation on some application with the help of utility class
	* add Excel to the test data folder and read the data from this file 
	* and use that data in application to perform some operation
*/
public class FDCalculator {
	
	public static void main(String[]args) throws IOException, InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		
//		String filePath=System.getProperty("user.dir")+"\\Testdata\\caldata.xlsx";
		String filePath="/Users/KiranKumar/eclipse-workspace/kiran_selenium_webdriver/Testdata/caldata.xlsx";
		System.out.println(filePath);
		
		int rows=ExcelUtils.getRowCount(filePath, "Sheet1");
		for(int i=1;i<=rows;i++) 
		{
			//1) Read data from Excel
			String pric=ExcelUtils.getCellData(filePath, "Sheet1", i, 0);
			String ROI=ExcelUtils.getCellData(filePath, "Sheet1", i, 1);
			String Per1=ExcelUtils.getCellData(filePath, "Sheet1", i, 2);
			String Per2=ExcelUtils.getCellData(filePath, "Sheet1", i, 3);
			String Freq=ExcelUtils.getCellData(filePath, "Sheet1", i, 4);
			String exp_MarValue=ExcelUtils.getCellData(filePath, "Sheet1", i, 5);
			
			//2)Pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(pric);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(ROI);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(Per1);
			
			Thread.sleep(5000);
			try 
			{
				driver.findElement(By.xpath("//button[@id='wzrk-cancel']")).click();
				System.out.println("Handeled Popup");
			}
			catch(Exception e)
			{
				
			}
			
//			Select dropdown = new Select(driver.findElement(By.id("tenurePeriod")));
//			for (WebElement option : dropdown.getOptions()) {
//			    System.out.println(option.getText());
//			}

			Select predrp = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			predrp.selectByVisibleText(Per2);
//			predrp.selectByValue(Per2);
			
			JavascriptExecutor js=(JavascriptExecutor)driver;
			WebElement ele = driver.findElement(By.xpath("//Select[@id='frequency']"));
			js.executeScript("arguments[0].scrollIntoView();", ele);
//			System.out.println(js.executeScript("return window.pageYOffset;"));
			
			Select Frequency = new Select(driver.findElement(By.xpath("//Select[@id='frequency']")));
			Frequency.selectByVisibleText(Freq);
			
			driver.findElement(By.xpath("//*[@class=\"CTR PT15\"]/a[1]")).click();
			
			//3) Validation
			String actualValue=driver.findElement(By.xpath("//span[@id='resp_matval']/strong")).getText();
			
			if(Double.parseDouble(exp_MarValue) == Double.parseDouble(actualValue)) 
			{
				System.out.println("Test Pass");
				ExcelUtils.setCellData(filePath, "Sheet1", i, 7, "Passed");
				ExcelUtils.fillGreenColor(filePath, "Sheet1", i, 7);
			}
			else 
			{
				System.out.println("Test Failed");
				ExcelUtils.setCellData(filePath, "Sheet1", i, 7, "Failed");
				ExcelUtils.fillRedColor(filePath, "Sheet1", i, 7);
			}
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@class='PL5']")).click();

		}
		driver.quit();
	
	}

}














