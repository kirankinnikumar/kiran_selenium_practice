package day36;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
		WebElement txt_field1=driver.findElement(By.xpath("//textarea[@id='inputText1']"));
		txt_field1.sendKeys("Hello i am passing the text in txt_field 1 ");
		Actions act =new Actions(driver);
		
		//select the text from field1
		act.keyDown(Keys.COMMAND).sendKeys("a").keyUp(Keys.COMMAND).perform();
		
		//copy the text from field1
		act.keyDown(Keys.COMMAND).sendKeys("c").keyUp(Keys.COMMAND).perform();
		
		//click on tab button in keyboard
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		//Paste the copied text from text-field1 to text-field2
		act.keyDown(Keys.COMMAND).sendKeys("v").keyUp(Keys.COMMAND).perform();
		
	}

}
