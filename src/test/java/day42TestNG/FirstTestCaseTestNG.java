package day42TestNG;

import org.testng.annotations.Test;

/*
TestNG -Test New Generation
java based unit testing tool.

Advantages:
1) Test cases & test suites
2) Grouping of test cases.
3) Prioritize
4) Parameterization
5) parallel testing
6) Reports

TestNG configuration :
1) Install testng in eclipse
2) add testing library to build path / add testing dependency in pom.xml

@Test -> annotation
1) TestNG execute test methods based on alphabetical order Based on the method initial character
2) @Test(priority=num) controls the order of execution.
3) Once you provide priority to the test methods, then order of methods is not considered 
(which means if you keep that method in the last and give priority as 1st it will execute this method 1st only)
4) priorities can be random numbers( no need to have consecutive numbers) 
(priority numbers can be any thing but it will pick ascending order)
5) If you don't provide priority then default value is Zero (0).
6) If the priorities are same then again execute methods in alphabetical order (if the priority is not given for 2 different methods then it will execute based on the alphabetical order)
7) Negative values are allowed in priority (and the lowest value will get executed 1st)
8) TestNG execute test methods only if they are having @Test annotation.



execute test cases using testng xml file
test xml file :
1) generate automatically 
2) manually

how to generate automatically =>  right click on class -> select testNG and select convert to testNG -> select this package path and finish
(if we generate the XML file automatically, we can get only the default structure of the xml, if you want to add the different attributes then need to do it manually only)
how to do manually => right click on the package -> select file -> name with .xml -> create

Test suite---›test cases-----›test steps 
xml file----›classes----> Test methods


2 things achieved through xml :
ーーーーーーーーーーーーーーーーーー
	1) executed group of test cases as a 1 suite
	2) we can generate testing reports (default) (if we run the xml then only the report will get generated) (Path : TestOutput-> Emailable report and index html -> open with system editor))

*/


public class FirstTestCaseTestNG 
{	
	/*
	 * open application
	 * login
	 * logout
	 */
	
	@Test(priority=1)
	void openapp() 
	{
		System.out.println("Open the application");
	}
	
	
	void login() 
	{
		System.out.println("login to the application");
	}
	
	@Test(priority=3)
	void logout() 
	{
		System.out.println("Logout from the application");
		
	}

}
