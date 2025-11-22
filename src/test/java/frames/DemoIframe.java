package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoIframe {

	  public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();

	        driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe_height_width");

	        driver.manage().window().maximize();

	        Thread.sleep(3000);

	        // Switch to the outer iframe (the W3Schools code editor)
	        driver.switchTo().frame("iframeResult");

	        // Now inside that iframe, switch to the nested iframe
	        WebElement innerFrame = driver.findElement(By.tagName("iframe"));
	        driver.switchTo().frame(innerFrame);

	        // Get the text of a heading inside the inner iframe
	        String heading = driver.findElement(By.tagName("h1")).getText();
	        System.out.println("Text inside iframe: " + heading);

	        // Switch back to main content
	        driver.switchTo().defaultContent();

	        Thread.sleep(2000);
	        driver.close();
	    }
}
