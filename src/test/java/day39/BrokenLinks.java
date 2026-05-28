package day39;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


//status code>=400 broken link
//status code ‹400 not a broken

public class BrokenLinks {

	public static void main(String[] args) {
		int Brokenlinkcount=0;

		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		//Capture all the links from the page
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total number of links :"+links.size());
		
		
		for(WebElement linkElement:links) 
		{
			String hrefattValue=linkElement.getAttribute("href");
			if(hrefattValue==null || hrefattValue.isEmpty()) 
			{
				System.out.println("href attribute value is empty or null so not possible to check");
				continue;
			}
			
		    // hit URL to the server
			try {
			URL LinkURL= new URL(hrefattValue); //convert href attribute to URL format
			HttpURLConnection conn=(HttpURLConnection) LinkURL.getContent(); // open connection to the server 
			conn.connect(); // Connect to server and send request to the server
			
			if(conn.getResponseCode()>=400) 
			{
				System.out.println(hrefattValue+" It's broken link");
				Brokenlinkcount++;
			}
			else{
				System.out.println(hrefattValue+" Not a broken link");
			}
			
			}
			catch(Exception e)
			{
				
			}
			
		}
		System.out.println("number of broken links are : "+Brokenlinkcount);

	}

}













