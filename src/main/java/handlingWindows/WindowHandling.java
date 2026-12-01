package handlingWindows;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class WindowHandling {
	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/windows");
		
		// get windowHandle
		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);
		
		driver.findElement(By.linkText("Click Here")).click();	
		
		// get windowHandles
		Set<String> allWindow = driver.getWindowHandles();
		System.out.println(allWindow);
		
		// switch to child
		for(String window: allWindow) {
			if(!window.equals(parentWindow)) {
				driver.switchTo().window(window);
			}
		}
		// print the child title
		System.out.println("Child: "+driver.getTitle());
		
		// switch back to parent
		driver.switchTo().window(parentWindow);
		
		// print the parent title
		System.out.println("Parent: "+driver.getTitle());
		
		// quit the browser
		driver.quit();
	
		
	}
}
