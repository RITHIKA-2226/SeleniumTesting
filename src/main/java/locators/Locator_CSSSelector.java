package locators;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class Locator_CSSSelector {
	public static void main(String args[]) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		driver.findElement(By.cssSelector("#username")).sendKeys("rithika@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[type='submit']")).click();
	}
}
