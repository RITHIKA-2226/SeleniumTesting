package handlingWaits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class ImplicitWaitDemo {
    public static void main(String args[]){
        // Launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Browser launched Successfully");

        // opens website
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		System.out.println("Website opened successfully");
		
		// configure implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Implicit wait configured");
		
		// locate and click start
		WebElement startButton = driver.findElement(By.tagName("button"));
		startButton.click();
		System.out.println("Start button clicked");
		
		//locate hello world
		WebElement result = driver.findElement(By.id("finish"));
		System.out.println(result.getText());
		
		//close browser
		driver.quit();
		System.out.println("Browser closed successfully");

        
    }
}
