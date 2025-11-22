package dragandrop;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demp1 {
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.guru99.com/test/drag_drop.html");

        // Source and target elements
        WebElement source = driver.findElement(By.xpath("//a[text()=' BANK ']"));
        WebElement target = driver.findElement(By.id("bank"));

        Actions actions = new Actions(driver);

        // Perform drag and drop
        actions.dragAndDrop(source, target).perform();

        Thread.sleep(5000);

        // Verification
        if (driver.findElement(By.xpath("//ol[@id='bank']/li")).isDisplayed()) {
            System.out.println(" Drag and Drop Passed!");
        } else {
            System.out.println(" Drag and Drop Failed!");
        }

        driver.close();
    }
	
}
