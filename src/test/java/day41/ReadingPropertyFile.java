package day41;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingPropertyFile {

	public static void main(String[] args) throws IOException {
		FileInputStream file = new FileInputStream("/Users/KiranKumar/eclipse-workspace/kiran_selenium_webdriver/Testdata/config.properties");
		
		//Creating Obj for Property file
		Properties PropertiesObj= new Properties();
		//Loading property file
		PropertiesObj.load(file);
		
		//Reading data from property file
		String URL=PropertiesObj.getProperty("URL");
		String Name=PropertiesObj.getProperty("Name");
		String Qualify=PropertiesObj.getProperty("Qualification");
		String Wife=PropertiesObj.getProperty("Spouse");
		String Job=PropertiesObj.getProperty("Profession");

		System.out.println(URL+" "+Name+" "+Qualify+" "+Wife+" "+Job);
	}

}
