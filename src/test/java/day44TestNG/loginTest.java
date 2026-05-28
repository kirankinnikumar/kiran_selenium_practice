package day44TestNG;

import org.testng.annotations.Test;

/*
 @Test
priority 
dependsOnMethods 
groups

group name can be anything
only through XML file grouping is possible

scenarios :
1) all sanity tests
2) all regression tests
3) all sanity but not regression
4) all regression but not sanity
5) all methods which are belongs to both sanity & regression

syntax in the xml is :

<groups>
    <run>
    	<include name="sanity"></include> // this will tell which group to execute(sanity) (if include tag is missing then it will execute all methods)
    	<exclude name="regression"></exclude> // this will exclude the group mentioned(regression)
    </run>
</groups>

loginByfacebook - sanity
loginby emial -sanity
login by twitter -sanity

signupbyfacebook -regression 
signupbytwitter -regression 
signupbyemail - regression

paymentinrupees 
paymentindollars

- sanity, regression (functional)
- sanity, regression (functional)
 */
public class loginTest {

	@Test(priority=1,groups= {"sanity"})
	void loginByEmail() {
		System.out.println("This login by email");
	}
	@Test(priority=2,groups= {"sanity"})
	void loginByFacebook() {
		System.out.println("This login by Facebook");
	}
	@Test(priority=3,groups= {"sanity"})
	void loginByTwitter() {
		System.out.println("This login by Twitter");
	}
}
