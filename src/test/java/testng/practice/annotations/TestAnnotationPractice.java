package testng.practice.annotations;

import org.testng.annotations.Test;
public class TestAnnotationPractice {
	@Test
	public void loginTest() {
		System.out.println("Login Test Executed");
	}
	@Test
	public void searchTest() {
		System.out.println("Search Test Executed");
	}
	@Test
	public void paymentTest() {
		System.out.println("Payment Test Executed");
	}
	public void normalMathod() {
		System.out.println("Normal Java Mathod");
	}
}
