package userInteractions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
public class KeyBoardEvents {
	public static void main(String args[]) {
		//Launch browser
		WebDriver driver = new ChromeDriver();
		
	    driver.manage().window().maximize();
	    
	    driver.get("https://the-internet.herokuapp.com/inputs");
	    
	    //locate textbox
	    WebElement input = driver.findElement(By.tagName("input"));
	    
	    // create action obj
	    Actions actions = new Actions(driver);
	    
	   // Enter text
	    actions.sendKeys(input, "hello").perform();
	    
	    // select all
	    actions.keyDown(Keys.RIGHT_CONTROL)
	    .sendKeys("a")
	    .keyUp(Keys.RIGHT_CONTROL)
	    .perform();
	    
	    //copy
	    actions.keyDown(Keys.CONTROL)
        .sendKeys("c")
        .keyUp(Keys.CONTROL)
        .perform();

	    // Move to next element using Tab
        actions.sendKeys(Keys.TAB).perform();

        // Press Enter
        actions.sendKeys(Keys.ENTER).perform();

        // Hold Shift and type
        actions.keyDown(Keys.SHIFT)
               .sendKeys("hello")
               .keyUp(Keys.SHIFT)
               .perform();

        // Paste (Ctrl + V)
        actions.keyDown(Keys.CONTROL)
               .sendKeys("v")
               .keyUp(Keys.CONTROL)
               .perform();

        System.out.println("Keyboard events executed");

        driver.quit();
	    
	    
	    
	    
	}
	

	

}
