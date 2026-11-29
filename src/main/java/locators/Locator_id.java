package locators;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_id {
	public static void main(String args[]) {
	//launch browser
	System.setProperty("webdriver.chrome.driver",
			"./drivers/chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	//load the url - to load use "get"
	driver.get("https://accounts.google.com/");
	// enter email
	driver.findElement(By.id("identifierId")).sendKeys("rithikasaravanann@gmail.com");
	
	
	}
}
