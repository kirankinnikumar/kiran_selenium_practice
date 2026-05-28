package day47TestNgPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


/*



 */


// using PageFactory
public class LoginPage2 {

	WebDriver driver;
	
	
	//constructor
	LoginPage2(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);//MANDATORY (this will initiate the driver to find the elements which is using in the find element locators)
	}
	
	
	//Locators 
	// we will save the elements in WebElement type with FindBy annotation 
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement txt_Un;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement  txt_Pw;
	
	@FindBy(xpath="//button[normalize-space() ='Login']")
	WebElement Btn_login;
	
	
	//Action methods
	public void setUserName(String user) 
	{
		txt_Un.sendKeys(user);
	}
	
	public void setpassword(String pwd) 
	{
		txt_Pw.sendKeys(pwd);
	}
	
	public void clickLogin() 
	{
		Btn_login.click();;
	}
	
}
