
package userInteractions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

    public static void main(String[] args) {

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open website
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        // Create Actions object
        Actions actions = new Actions(driver);

        // Locate source and target
        WebElement source = driver.findElement(By.id("column-a"));
        WebElement target = driver.findElement(By.id("column-b"));

        // 1. Drag and Drop
        actions.dragAndDrop(source, target).perform();

        // 2. Drag and Drop by coordinates
        actions.dragAndDropBy(source, 100, 50).perform();

        // 3. Click and Hold
        actions.clickAndHold(source).perform();

        // 4. Release
        actions.release().perform();

        System.out.println("Drag and Drop operations executed");

        driver.quit();
    }
}
