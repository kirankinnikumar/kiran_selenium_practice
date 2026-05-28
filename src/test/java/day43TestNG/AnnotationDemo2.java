package day43TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
TC2
---
1) Login -- @BeforeClass
2) Search -- @Test
3) Adv search -- @Test
4) Logout -- @AfterClass

 */
public class AnnotationDemo2 {
	@BeforeClass // execute before the class start
	void login() {
		System.out.println("This is Login");
	}
	
	@Test (priority=1)
	void search() {
		System.out.println("This is search");
	}
	@AfterClass // execute after the class completion
	void logout() {
		System.out.println("This is Logout");
	}
	@Test(priority=2)
	void advancedSearch() {
		System.out.println("This is Advanced search");
	}
}
