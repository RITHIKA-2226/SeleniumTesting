package locators;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_partailLink {
	public static void main(String args[]) {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		driver.findElement(By.partialLinkText("Forgot")).click();
		
	}
}
