package day30;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrame {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//In frame we can pass with name, id, WebElement, index
		/** 
		driver.switchTo().frame(name);
		driver.switchTo().frame(id);
		driver.switchTo().frame(WebElement);
		driver.switchTo().frame(index);	
		**/
//		List <WebElement> Framecount =driver.findElements(By.xpath("//frame"));
//		System.out.println(Framecount.size());
		//Frame1
		WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1);//switch to fame1
		driver.findElement(By.xpath("//Input[@name='mytext1']")).sendKeys("Welcome");
		
		driver.switchTo().defaultContent();//go back to main page
		
		//Frame2
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);//switch to frame2
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Hello");

		driver.switchTo().defaultContent();
		//Frame3
		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);//switch to fame3
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("myself kiran");
			
		//inner frame part of frame3
		driver.switchTo().frame(0);
		WebElement rdbutton=driver.findElement(By.xpath("//*[@id='i9']//*[@class='AB7Lab Id5V1']/div"));
		JavascriptExecutor js = (JavascriptExecutor) driver;	
		js.executeScript("arguments[0].click();", rdbutton);
		
		driver.switchTo().defaultContent();
	}
	
}
