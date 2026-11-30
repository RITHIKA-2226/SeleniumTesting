package handlingDropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownHandling {
	public static void main(String args[]) {
		// Launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Browser launched Successfully");
		// opens website
		driver.get("https://the-internet.herokuapp.com/dropdown");
		System.out.println("Website opened successfully");
		// locate dropdown
		WebElement dropdown = driver.findElement(By.id("dropdown"));
		System.out.println("Dropdown located successfully");
		// create select obj
		Select select = new Select(dropdown);
		// get the currently selected option
		System.out.println("Initially selected: "+select.getFirstSelectedOption().getText());
		// select option1 using visible text
		select.selectByVisibleText("Option 1");
		System.out.println("Selected: "+select.getFirstSelectedOption().getText());
		// select option 2 using value
		select.selectByValue("2");
		System.out.println("Selected: "+select.getFirstSelectedOption().getText());
		// select option using index
		select.selectByIndex(1);
		System.out.println("Selected: "+select.getFirstSelectedOption().getText());
		// check dropdown is multi-select
		System.out.println("Is multiple: "+select.isMultiple());
		// close the browser
		driver.quit();
		System.out.println("Browser closed successfully");
	}
}
