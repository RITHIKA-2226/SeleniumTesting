package handlingTables;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandling {

    public static void main(String args[]) {
    	// launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        // opens website
        driver.get("https://the-internet.herokuapp.com/tables");
        System.out.println("Web Table opened successfully");

        // locate first table
        WebElement table = driver.findElement(By.id("table1"));
        
        // count rows
        int rows = table.findElements(By.tagName("tr")).size();
        
        // count columns
        int cols = table.findElements(By.tagName("th")).size();
        
        System.out.println("Total rows: "+rows);
        System.out.println("Total columns: "+cols);
        
        
        WebElement cell = table.findElement(By.xpath(".//tr[2]/td[1]"));
        System.out.println("cell value: "+cell.getText());
        
        // Get the first employee row
        WebElement row = table.findElement(By.xpath(".//tr[2]"));

        // Get all cells in that row
        List<WebElement> cells = row.findElements(By.tagName("td"));

        // Print each cell value
        for (WebElement data : cells) {
            System.out.println(data.getText());
        }
        
       // Get all rows from the table
        List<WebElement> allRows = table.findElements(By.tagName("tr"));
        // Retrieve the email column (3rd column)
        for (int i = 1; i < allRows.size(); i++) {
            WebElement email = allRows.get(i).findElement(By.xpath("./td[3]"));
            System.out.println("Email: " + email.getText());
        }
        
     // Get all rows
        List<WebElement> rowsList = table.findElements(By.tagName("tr"));

        // Loop through each row
        for (WebElement currentRow : rowsList) {
            // Get all cells in the current row
            List<WebElement> columnsList =
                    currentRow.findElements(By.xpath("./th | ./td"));
            // Loop through each cell
            for (WebElement column : columnsList) {
                System.out.print(column.getText() + " | ");
            }
            System.out.println();
        }
        
        // qit the browser
        driver.quit();
    }
}