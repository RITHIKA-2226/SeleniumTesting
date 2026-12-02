package testng.practice.configuration;

import org.testng.annotations.Test;
public class PriorityPractice {
	
	@Test(priority = 2)
	public void searchTest() {
		System.out.println("Search TEst");
	}
	
	@Test(priority = 3)
	public void paymentTest() {
		System.out.println("Payment Test");
	}
	
	@Test(priority = 1)
	public void loginTest() {
		System.out.println("Login Test");
	}
	
	@Test
	public void registrationTest() {
		System.out.println("Registration Test");
	}
}
