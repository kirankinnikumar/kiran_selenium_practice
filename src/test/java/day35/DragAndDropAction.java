package day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html#google_vignette");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		WebElement Madrid=driver.findElement(By.xpath("//div[@id='box7']"));
		WebElement UnitedStates=driver.findElement(By.xpath("//div[@id='box103']"));
		act.dragAndDrop(Madrid, UnitedStates).build().perform();
		

	}

}
