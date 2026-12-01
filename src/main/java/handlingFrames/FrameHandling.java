package handlingFrames;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {
	public static void main(String args[]) {
		// Launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// opens website
		driver.get("https://the-internet.herokuapp.com/frames");
		System.out.println("Website opened successfully");
	}
}
