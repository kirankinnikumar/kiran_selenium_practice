package day44TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
/*
 dependsOnMethods if the dependent method is failed then this method will not get executed
 syntax :
 dependsOnMethods= {"method name1", "method name2"｝
 */
public class DependencyMethods {

	@Test(priority=1)
	void openapp() {
		Assert.assertTrue(true);

	}
	
	@Test(priority=2,dependsOnMethods= {"openapp"})
	void login() {
		Assert.assertTrue(true);

	}
	@Test(priority=3,dependsOnMethods= {"login"})
	void search() {
		Assert.assertTrue(false);

	}
	@Test(priority=4,dependsOnMethods= {"login","search"})//dependent on both methods login,search
	void advsearch() {
		Assert.assertTrue(true);

	}
	@Test(priority=5,dependsOnMethods= {"login"})
	void logout() {
		Assert.assertTrue(true);

	}
}
