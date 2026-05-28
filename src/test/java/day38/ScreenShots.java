package day38;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



/*
 
 
 
 */
public class ScreenShots {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) full page screenshot
		/*
		TakesScreenshot ts=(TakesScreenshot)driver;//takesscreenshot is an interface
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir")+"/screenshots/fullpage.png");
		sourcefile.renameTo(targetfile);//copy sourcefile to targetfile
		*/
			 
		//2) capture the screenshot of specific section 
		WebElement DynamicWebTable=driver.findElement(By.xpath("//*[@id='HTML12']"));
		File sourcefile = DynamicWebTable.getScreenshotAs(OutputType.FILE);
		File targetfile = new File(System.getProperty("user.dir")+"/screenshots/specificscreen.png");
		sourcefile.renameTo(targetfile);
		
				

	}

}
