package day44TestNG;

import org.testng.annotations.Test;

public class signUpTest {

	@Test(priority=1,groups= {"regression"})
	void signupByemail() {
		System.out.println("this is signup email...");
	}
	@Test(priority=1,groups= {"regression"})
	void signupByfacebook() {
		System.out.println("this is signup facebook...");
	}
	@Test(priority=1,groups= {"regression"})
	void signupBytwitter() {
		System.out.println("this is signup twitter...");
	}
}
