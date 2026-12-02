package userInteractions;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {
	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/hovers");
		
		// creates Actions
		Actions action = new Actions(driver);
		System.out.println("Actions created successfully");
		// quit browser
		driver.quit();
		
	}
}
