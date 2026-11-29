package handlingIO;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_io {
	public static void main(String args[]) {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/edit");
		//Enter your full Name
		driver.findElement(By.id("fullName")).sendKeys("rithikasaravanann");
		
		//Append a text and press keyboard tab
		driver.findElement(By.id("join")).sendKeys(" person");
		
		//What is inside the text box - get attribute
		String name = driver.findElement(By.id("getMe")).getAttribute("value");
		System.out.println(name);
		
		//clear the text
		driver.findElement(By.id("clearMe")).clear();
		
		//Confirm edit field is disabled
		boolean enabled = driver.findElement(By.id("noEdit")).isEnabled();
		System.out.println(enabled);
		
		//Confirm text is readonly
		String isread = driver.findElement(By.id("dontwrite")).getAttribute("readonly");
		System.out.println(isread);
		
		//quit driver
		driver.quit();

	}
}
