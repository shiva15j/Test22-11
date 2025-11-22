package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class DynamicDropdownDemo {

	 public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();

	        driver.get("https://www.google.com/");
	        driver.manage().window().maximize();

	        Thread.sleep(2000);

	        // Locate Google search box
	        WebElement searchBox = driver.findElement(By.name("q"));
	        searchBox.sendKeys("selenium");

	        // Wait for suggestions to load
	        Thread.sleep(2000);

	        // Capture all dynamic suggestions
	        List<WebElement> suggestions = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));

	        System.out.println("Total suggestions found: " + suggestions.size());

	        // Loop through each suggestion and click on "selenium webdriver"
	        for (WebElement suggestion : suggestions) {
	            String text = suggestion.getText();
	            System.out.println(text);

	            if (text.toLowerCase().contains("selenium webdriver")) {
	                suggestion.click();
	                break;
	            }
	        }

	        Thread.sleep(3000);
	        System.out.println("Final Page Title: " + driver.getTitle());

	        driver.close();
	    }
}
