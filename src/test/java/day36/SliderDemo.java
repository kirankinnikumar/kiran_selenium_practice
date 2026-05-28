package day36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/#google_vignette");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);

		//Min Slider
		WebElement min_slider=driver.findElement(By.xpath("(//*[@class='ui-slider-handle ui-corner-all ui-state-default'])[1]"));
		System.out.println("location of the minslider is "+min_slider.getLocation());
		act.dragAndDropBy(min_slider, 159, 250).perform();
		System.out.println("location of the minslider after "+min_slider.getLocation());
		
		Thread.sleep(3000);
		//Max Slider
		WebElement max_slider=driver.findElement(By.xpath("//span[2]")); 
		System.out.println("location of the maxslider is"+max_slider.getLocation());
		act.dragAndDropBy(max_slider,-100, 252).perform();
		System.out.println("location of the maxslider after "+max_slider.getLocation());
	}

}
