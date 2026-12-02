package javaScriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class JavaScriptExecutorDemo {
	public static void main(String args[]) {
		// Launch browser
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open website
        driver.get("https://the-internet.herokuapp.com/");

        // Convert WebDriver into JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Execute JavaScript alert
        js.executeScript("alert('Hello Selenium')");

        // Close alert
        driver.switchTo().alert().accept();

        // Close browser
        driver.quit();
	}
}
