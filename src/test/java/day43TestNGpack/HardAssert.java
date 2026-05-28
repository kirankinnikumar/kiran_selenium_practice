package day43TestNGpack;

import static org.testng.Assert.assertNotEquals;

import org.testng.Assert;
import org.testng.annotations.Test;
/*
 Hard assert are the methods derived directly from the Assert class
 limitation in hard assertions :
 1) if we put hard assertions program will stop then and there and the below lines will not get executed
 
 
 
Hard assertions
we can access from "Assert" class methods are static
* if hard assertion failed then rest of the statements will not be executed.

software assertion I
we can access though "SoftAssert" object
SoftAssert sa=new SoftAssert();
sa.assertTrue ()
if soft assertion got failed then rest of the statements still execute.
 */
		
public class HardAssert {

	@Test
	void test() {
//		Assert.assertEquals("xyz", "xyz");//true
//		Assert.assertEquals(123, 345);//false
//		Assert.assertEquals(123, 123);//true
//		Assert.assertEquals(123, "jdj");//false

//		Assert.assertNotEquals(123, 123);//false
//		Assert.assertNotEquals(123,121);//true
		
//		Assert.assertTrue(false);//false
//		Assert.assertTrue(true);//true
//		Assert.assertTrue(1==1);//true
//		Assert.assertTrue(1==3);//false
		
//		Assert.assertFalse(false);//true
//		Assert.assertFalse(2==2);//false
//		Assert.assertFalse(1==2);//true
		
		Assert.fail();
	}
}
