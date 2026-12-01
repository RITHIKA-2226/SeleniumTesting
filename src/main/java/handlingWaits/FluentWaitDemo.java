package handlingWaits;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.NoSuchElementException;

public class FluentWaitDemo {
	public static void main(String args[]){
		
		// Launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Browser launched successfully");
		
		//opens the website
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		System.out.println("Website opened successfully");
		
		// locate and click the start button
		WebElement startbutton = driver.findElement(By.tagName("button"));
		startbutton.click();
		System.out.println("Start button clicked");
		
		// fluent wait with a 20-sec timeout
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
			    .withTimeout(Duration.ofSeconds(20))
			    .pollingEvery(Duration.ofSeconds(2))
			    .ignoring(NoSuchElementException.class);
		
		// wait until the result become visible
		WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
		 System.out.println("Result: "+ result.getText());

		// close the browser
		driver.quit();
		System.out.println("Browser closed successfully");
		
	}
}
