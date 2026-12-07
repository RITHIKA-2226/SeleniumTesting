package testng.practice.datadriven;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class DataProviderPractice {
	@DataProvider(name = "loginData")
	public Object[][] getData(){
		return new Object[][] {
			{"admin","user123"},
			{"user1", "user123"},
			{"testuser","test123"}
		};
	}
	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) {
		
		System.out.println("username"+username);
		System.out.println("password"+password);
		System.out.println("-------------");
	}
}
