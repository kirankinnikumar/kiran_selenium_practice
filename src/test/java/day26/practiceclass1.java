package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practiceclass1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		System.out.println(driver.getWindowHandle());
		WebElement pageHeading = driver.findElement(By.xpath("//*[text()=\"For Selenium, Cypress & Playwright\"]"));
		pageHeading.isDisplayed();
		boolean name_txtfld = driver.findElement(By.xpath("//*[@placeholder=\"Enter Name\"]")).isEnabled();
		System.out.println("name_txtfld is "+ name_txtfld);
		boolean phone_txtfld = driver.findElement(By.xpath("//*[@placeholder=\"Enter Phone\"]")).isEnabled();
		System.out.println("phone_txtfld is "+phone_txtfld);
		boolean male_rdbtn = driver.findElement(By.xpath("//*[@id=\"male\"]")).isEnabled();
		System.out.println("male_rdbtn is "+male_rdbtn);
		boolean female_rdbtn = driver.findElement(By.xpath("//*[@id=\"female\"]")).isSelected();
		System.out.println("female_rdbtn is "+female_rdbtn);
		boolean saturday_chkbxb = driver.findElement(By.xpath("//*[@id=\"saturday\"]")).isSelected();
		System.out.println("saturday_chkbxb is "+saturday_chkbxb);
		boolean country_drpdwn = driver.findElement(By.xpath("//*[@id=\"country\"]")).isSelected();
		System.out.println("country_drpdwn is "+country_drpdwn);

	}

}
