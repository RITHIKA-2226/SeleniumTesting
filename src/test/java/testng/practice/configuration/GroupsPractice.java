package testng.practice.configuration;

import org.testng.annotations.Test;
public class GroupsPractice {

	@Test(groups = "smoke")
	public void loginTest() {
		System.out.println("Login Test");
	}
	@Test(groups = "smoke")
	public void searchTest() {
		System.out.println("Search Test");
	}
	@Test(groups = "regression")
	public void paymentTest() {
		System.out.println("Payment test");
	}
	@Test(groups = "regression")
	public void exitTest() {
		System.out.println("Exit search");
	}
}
