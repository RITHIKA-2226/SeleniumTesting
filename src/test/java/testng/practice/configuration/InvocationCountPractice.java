package testng.practice.configuration;

import org.testng.annotations.*;
public class InvocationCountPractice {
	@Test(invocationCount = 5)
	public void loginTest() {
		System.out.println("Login Test Executed");
	}
	
	@Test(invocationCount = 5)
	public void SearchTest() {
		System.out.println("Search Test Executed");
	}
}
