package handlingWaits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class ExplicitWaitDemo {
	public static void main(String args[]) {
		// Launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Browser launched Successfully");
		
		// opens website
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		System.out.println("Website opened successfully");
		
		// locate and click the start button
		WebElement startbutton = driver.findElement(By.tagName("button"));
		startbutton.click();
		System.out.println("Start button clicked");
		
		// explicit wait of 10 sec
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		 WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
		 System.out.println("Result: "+ result.getText());
		 
		//close browser
		driver.quit();
		System.out.println("Browser closed successfully");
	}
}
