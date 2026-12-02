package testng.practice.assertions;

import org.testng.Assert;
import org.testng.TestNG;
import org.testng.annotations.Test;
public class AssertionPractice {
	@Test
	public void LoginTest() {
		
		String actualTitle = "DashBoard";
		String expectedTitle = "DashBoard";

		Assert.assertEquals(actualTitle, expectedTitle);
		System.out.println("Login Test Passed");
		
	}
	public void paymentTest() {
		int actualamt = 2000;
		int expectedamt = 2000;
		
		Assert.assertEquals(actualamt, expectedamt);
		
		System.out.println("Payment Test Passed");
		
	}
	
}
