package launchingBrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverNavCmd {
	public static void main(String args[])throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		// open a webpage
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		// navigate to url
		driver.navigate().to("https://www.youtube.com");
		Thread.sleep(2000);
		// navigate forward
		driver.navigate().forward();
		Thread.sleep(2000);
		// refresh page
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.quit();
		
	}
}
