package day43TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
/*
Annotations :

@Test

@BeforeMethod 
@AfterMethod

@BeforeClass 
@AfterClass

@BeforeTest 
@AfterTest

@BeforeSuite 
@AfterSuite
*/

/*
TC1 :

1)Login-- @BeforeMethod
2)Search-- @Test
3)Logout-- @AfterMethod
4)Login
5)Advanced search-- @Test
6)Logout
*/

public class AnnotationDemo {

	
		@BeforeMethod // execute before the test method start
		void login() {
			System.out.println("This is Login");
		}
		
		@Test (priority=1)
		void search() {
			System.out.println("This is search");
		}
		@AfterMethod // execute after the test method completion
		void logout() {
			System.out.println("This is Logout");
		}
		@Test(priority=2)
		void advancedSearch() {
			System.out.println("This is Advanced search");
		}
		
		
}