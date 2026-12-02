package testng.practice.annotations;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class AnnotationLifecyclePractice {

		@BeforeClass
		public void beforeClass() {
			System.out.println("Before class: Starting applications");
		}
		
		@BeforeMethod
		public void BeforeMethod() {
			System.out.println("Before Method: Login setup");
		}
		
		@Test
		public void loginTest() {
			System.out.println("TestLogin");
		}
		
		 @Test
		 public void paymentTest() {
		     System.out.println("Test: Payment");
		 }

		 @AfterMethod
		 public void afterMethod() {
		     System.out.println("After Method: Cleanup");
		 }

		 @AfterClass
		 public void afterClass() {
		      System.out.println("After Class: Closing application");
		 }
		

}
