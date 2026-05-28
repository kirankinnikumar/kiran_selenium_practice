package day43TestNGpack;

import org.testng.Assert;
import org.testng.annotations.Test;

/*

2 kinds of assertions
1) Hard assertions
2) Soft assertions
 */

public class AssertionsDemo {

	@Test
	void testTitle() {
		 
		String ExpectedTitel = "Myname";
		String ActualTitel = "Mynam";
		/*
		if (ExpectedTitel.equals(ActualTitel)) {
			System.out.println("test passed");
		} else {
			System.out.println("test failed");
		}
		*/ //if i use the conditional statements to run my test, if the condition is 
		//failing then also it will pass the test in the report to over come this will go for assert methods
		
		//Assert.assertEquals(ExpectedTitel, ActualTitel);// now the test will be failed
		if (ExpectedTitel.equals(ActualTitel)) {
			System.out.println("test passed");
			Assert.assertTrue(true);
		} else {
			System.out.println("test failed");
			Assert.assertTrue(false);
			
		}
		

	}
}
