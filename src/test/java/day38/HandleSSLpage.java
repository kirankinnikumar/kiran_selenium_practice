package day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/*
1)SSL Pager Handling :
SSL page means the page which is not secured to use and skipping that access denied by using selenium
we use chrome options with SSL method
 
ChromeOptions options=new ChromeOptions);
options.setAcceptInsecureCerts(true); // accepts SSL certificates

2)to remove "Chrome is being controlled by automated test software"
ChromeOptions options=new ChromeOptions();
options.setExperimentalOption ("excludeSwitches", new String[] {"enable-automation"});


3)To run the tests in Incognito mode
ChromeOptions options=new ChromeOptions); 
options. addArguments("--incognito");
*/

public class HandleSSLpage {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true); // by default the parameter will be false should make it to true
		
		WebDriver driver =new ChromeDriver(options);
		driver.get("https://10.126.32.4:10002/hac/login.jsp");
		System.out.println("title of the page is "+driver.getTitle());

	}

}
