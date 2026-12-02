
package userInteractions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseEvents {

    public static void main(String args[]) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Create Actions object
        Actions actions = new Actions(driver);
        
        // single click
        driver.get("https://demoqa.com/buttons");

        WebElement clickbutton = driver.findElement(By.id("doubleClickBtn"));
        
        // Use a normal click on a suitable button
        WebElement clickButton = driver.findElement(By.xpath("//button[text()='Click Me']"));

       
        // Perform mouse click
        actions.click(clickButton).perform();

        System.out.println("Single click performed successfully");
        System.out.println(driver.findElement(By.id("dynamicClickMessage")).getText());
        
        // double click
        WebElement doubleClickButton = driver.findElement(By.id("doubleClickBtn"));
        actions.doubleClick(doubleClickButton).perform();
        System.out.println("Double click performed successfully");
        System.out.println(driver.findElement(By.id("doubleClickMessage")).getText());

        // Right Click

        WebElement rightClickButton =
                driver.findElement(By.id("rightClickBtn"));
        actions.contextClick(rightClickButton).perform();
        System.out.println("Right click performed successfully");
        // Verify result
        WebElement rightClickMessage =
                driver.findElement(By.xpath("//p[@id='rightClickMessage']"));
        System.out.println(rightClickMessage.getText());
        // Mouse hover


        driver.get("https://the-internet.herokuapp.com/hovers");

        WebElement image =
                driver.findElement(By.xpath("(//div[@class='figure'])[1]"));

        actions.moveToElement(image).perform();

        WebElement profileName =
                driver.findElement(By.xpath("(//div[@class='figcaption']/h5)[1]"));

        System.out.println("Hover result: " + profileName.getText());

        driver.quit();
    }
}
