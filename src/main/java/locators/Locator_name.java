package locators;
import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_name {
	public static void main(String args[]) throws InterruptedException{
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("Selenium Locators-name");
		Thread.sleep(2000);
		//click search
		driver.findElement(By.name("btnk")).sendKeys(Keys.ENTER);
	}
}
