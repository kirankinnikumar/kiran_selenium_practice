package day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//Single file Upload
		/*
		driver.findElement(By.xpath("//*[@id='filesToUpload']")).sendKeys("/Users/KiranKumar/Desktop/Book1.xlsx");
		
		if(driver.findElement(By.xpath("//ul[@id='fileList']/li")).getText().equals("Book1.xlsx"))
		{
			System.out.println("file is uploaded succesfully");
		}
		else {
			System.out.println("file is not uploaded");
			
		}
		*/
		
		//Muliple file Upload
		String file1= "/Users/KiranKumar/Desktop/Book1.xlsx";
		String file2= "/Users/KiranKumar/Desktop/Book2.xlsx";
		
		driver.findElement(By.xpath("//*[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		
		//Validation-1 Number of files uploaded
		int NoofFilesUploaded = driver.findElements(By.xpath("//ul[@id='fileList']/li")).size();
		if(NoofFilesUploaded==2) 
		{
			System.out.println("Files uploaded is correct");
			
		}
		else {
			System.out.println("Files uploaded in incorrect");
		}
		
		
		//Validation-2 Name of the file uploaded
		if(driver.findElement(By.xpath("//ul[@id='fileList']/li[1]")).getText().equals("Book1.xlsx") &&
		driver.findElement(By.xpath("//ul[@id='fileList']/li[2]")).getText().equals("Book2.xlsx"))
        {
        	System.out.println("File names Matching...");
	    }
		else {
			System.out.println("Files names are not mathcing");
		}
		

	}

}
