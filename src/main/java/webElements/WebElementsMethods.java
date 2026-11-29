package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
public class WebElementsMethods {
	public static void main(String args[]) {
		//System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		//launch website
		driver.get("https://www.saucedemo.com/");
		//Locate username textbox
		WebElement username = driver.findElement(By.id("user-name"));
		// isDisplayed() - Check visibility
		System.out.print("username displayed:"+username.isDisplayed());
		// isEnabled
		System.out.print("username enabled:"+username.isEnabled());
		// Enter username
		username.sendKeys("standard_user");
		// clear
		username.clear();
		// Enter username
		username.sendKeys("error_user");
		// Locate password textbox
		WebElement pass = driver.findElement(By.id("password"));
		// Enter pass
		pass.sendKeys("secret_sauce");
		// Locate Login button
		WebElement login = driver.findElement(By.id("login-button"));
		// click login button
		login.click();
		// get text
		WebElement text = driver.findElement(By.className("app_logo"));
		System.out.println("Text:"+ text.getText());
		// locate sorting dropdown
		WebElement dropdown = driver.findElement(By.className("product_sort_container"));
		Select select = new Select(dropdown);
		WebElement selectop = select.getFirstSelectedOption();
		System.out.println("Get selected option"+selectop.getText());
		System.out.println("Is option selected: " + selectop.isSelected());
		
		//driver.quit();
		
	}
}
