package day44TestNG;

import org.testng.annotations.Test;

public class PaymentTest {

	@Test(priority=1,groups= {"sanity","regression","functional"})//functional is the common name for both group
	void paymentInRupees() {
		System.out.println("payment in Rupees...");
	}
	@Test(priority=2,groups= {"sanity","regression","functional"})
	void paymentInDollers() {
		System.out.println("payment in Dollers...");
	}

}
