package day47TestNgPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/*
Page Object model

Test case
locators test methods---code---validations+Actions

2 Approaches to create page object classes
1) without using PageFactory
2) using PageFactory
*/

//this is a page object class which will contain
// 1. Elements
// 2. Action methods

//without using PageFactory
public class LoginPage {

	WebDriver driver;
	
	//constructor
	LoginPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	
	//Locators 
	// we will save the elements in by. variable type
	
	By txt_username_loc=By.xpath("//input[@placeholder='Username']");
	By txt_password_loc=By.xpath("//input[@placeholder='Password']");
	By btn_username_loc=By.xpath("//button[normalize-space() ='Login']");
	
	
	//Action methods
	public void setUserName(String user) 
	{
		driver.findElement(txt_username_loc).sendKeys(user);
	}
	
	public void setpassword(String pwd) 
	{
		driver.findElement(txt_password_loc).sendKeys(pwd);
	}
	
	public void clickLogin() 
	{
		driver.findElement(btn_username_loc).click();;
	}
	
}
