package launchingBrowser;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserCmd {
	public static void main(String args[]) {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		System.out.println("Title "+driver.getTitle());
		System.out.println("current url "+driver.getCurrentUrl());
		System.out.println("Window ID "+driver.getWindowHandle());
		System.out.println("Page Source "+driver.getPageSource().length());
		driver.quit();
		
	}
}
