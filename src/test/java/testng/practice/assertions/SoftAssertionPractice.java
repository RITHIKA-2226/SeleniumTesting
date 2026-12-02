package testng.practice.assertions;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class SoftAssertionPractice {
	@Test
	public void productTest() {
		
		SoftAssert soft = new SoftAssert();
		String actName = "samsung";
		String expName = "iphone";
		
		int actamt = 100000;
		int expamt = 100000;
		
		soft.assertEquals(actName, expName);
		System.out.println("Product name checked");
		
		soft.assertEquals(actamt, expamt);
		System.out.println("Price amount checked");
		
		System.out.println("All test completed");
	}
}
