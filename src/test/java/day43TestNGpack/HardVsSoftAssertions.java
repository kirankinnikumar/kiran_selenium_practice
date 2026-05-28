package day43TestNGpack;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {

	@Test//if you comment this test annotation that will not get executed
	//hard assertion is derived from Assert class (all the methods available in assert class are static methods)
	void test_hardAssert() {
		System.out.println("print 123.....");
		System.out.println("print 123.....");
		Assert.assertEquals(10,1);//Hard assert
		System.out.println("print 456.....");
		System.out.println("print 789.....");
		
	}
	
	//soft assertion is derived from softAssert class (all the methods available in softassert class are nonstatic methods hence we need to create the object for that class)
	
	@Test
	void test_softAssert() {
		System.out.println("print 123.....");
		System.out.println("print 123.....");
		SoftAssert Softast=new SoftAssert();//in softassert we have non static methods so need to create object
		Softast.assertEquals(1, 2);
		System.out.println("print 123.....");
		System.out.println("print 123.....");
		
		Softast.assertAll();//this method is mandatory if we are missing this then the test will pass by default (in hard assert we don't required this)
		
	}
	
	
}
