package testng.practice.parallel;

import org.testng.annotations.Test;
public class ParallelMethodsPractice {
	@Test
	public void loginTest() throws InterruptedException{
		System.out.println("LoginTest-"+Thread.currentThread().getId());
		Thread.sleep(1000);
	}
	@Test
	public void searchTest() throws InterruptedException{
		System.out.println("SearchTest-"+Thread.currentThread().getId());
		Thread.sleep(1000);
	}
	@Test
	public void paymentTest() throws InterruptedException{
		System.out.println("Payment Test-"+Thread.currentThread().getId());
		Thread.sleep(1000);
	}
}
