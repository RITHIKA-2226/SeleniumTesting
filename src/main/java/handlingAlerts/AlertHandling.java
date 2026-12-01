package handlingAlerts;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class AlertHandling {
	public static void main(String args[]) {
		// launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//opens the website
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		// click js alert button
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		
		// simple alert
		Alert alert = driver.switchTo().alert();
        System.out.println("Simple Alert: " + alert.getText());
		alert.accept();
		System.out.println("Simple alert accepted");
		
		// confirmation alert
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		Alert confirmAlert = driver.switchTo().alert();
		System.out.println("Confirmation Alert: "+confirmAlert.getText());
		confirmAlert.accept();
		System.out.println("Confirm alert accepted");
		
		// prompt alert
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Alert promptAlert = driver.switchTo().alert();
		System.out.println("Prompt alert: "+promptAlert.getText());
		promptAlert.sendKeys("Rithu");
		promptAlert.accept();
		System.out.println("Prompt alert accepted");
			
		// quit the browser
		driver.quit();
		
	}
}
