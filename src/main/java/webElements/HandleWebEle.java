package webElements;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HandleWebEle {
	public static void main(String args[]) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/checkbox");
		WebElement login = driver.findElement(By.id("login"));

		System.out.println(login.isDisplayed());
		System.out.println(login.isEnabled());

		login.click();
		
		
		WebElement checkbox = driver.findElement(By.xpath("//span[@class='rct-checkbox']"));
		System.out.print("Checkbox clicked:"+checkbox.isSelected());
		if(!checkbox.isSelected()) {
			checkbox.click();
		}
		System.out.println("Checkbox clicked:"+checkbox.isSelected());
		

		WebElement dropdown = driver.findElement(By.id("country"));

		Select select = new Select(dropdown);

		select.selectByVisibleText("India");
	}
}
