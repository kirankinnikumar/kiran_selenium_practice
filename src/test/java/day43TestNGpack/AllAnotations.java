package day43TestNGpack;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AllAnotations {
	
	
	@Test
	void abc() {
		System.out.println("this is abc from C1");
	}
	@BeforeTest
	void  bt() {
		System.out.println("this is beforetest method");
	}
	@AfterTest
	void at() {
		System.out.println("this is Aftertest method");
	}
	@BeforeSuite
	void bs() {
		System.out.println("this is BeforeSuite metod");
	}
	@AfterSuite
	void as() {
	}
	@BeforeMethod
	void search() {
		System.out.println("this is BeforeMethod");
	}
	@AfterMethod // execute after the method completion
	void logout() {
		System.out.println("this is AfterMethod");
	}
	@AfterSuite
	void sx() {
		System.out.println("this is AfterSuite metod");
	}
	
	@Test (priority=1)
	void tm1() {
		System.out.println("This is search");
	}
	
	@Test(priority=2)
	void tm2() {
		System.out.println("This is Advanced search");
	}
}
