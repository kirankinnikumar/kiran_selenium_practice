package day39;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 1.We cannot able to access the shadowdom elements by any xpaths and other web elements types
 2.We can only acces the shadow elements by using Css selectors
 3.In ShadowDOM there are 3 elements we can find
 > Document (DOM)
 > Shadow Host(the element hosting the shadow dom)
 > Shadow DOM (the element which is under the shadow Host, this ia the actual shadow element)
 > Shadow root (this is the shadow element to be get accesed in the page)
 4.Shadow DOM's is called as DOM's inside DOM (also called as Nested DOM)	 
 */
public class ShadowDom {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://dev.automationtesting.in/shadow-dom");
		driver.manage().window().maximize();
		
		SearchContext shadow=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);
//		String Text=shadow.findElement(By.cssSelector("#shadow-element")).getText();
//		System.out.println("Text of the shadow DOM element is ......."+Text);
		
//		Nested Shadow DOM element
		SearchContext shadow01= shadow.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
		String Text=shadow01.findElement(By.cssSelector("#nested-shadow-element")).getText();
		System.out.println("Nested shadow root element text is ...."+Text);
	}

}
