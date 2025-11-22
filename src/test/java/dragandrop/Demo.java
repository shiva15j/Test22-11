package dragandrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/drag_and_drop");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		Actions builder = new Actions(driver);

		WebElement from = driver.findElement(By.id("column-a"));

		WebElement To = driver.findElement(By.id("column-b"));

		Thread.sleep(2000);
		builder.dragAndDrop(from, To).perform();

//		String textTo = To.getText();
//
//		if (textTo.equals("A")) {
//			System.out.println("Drag and Drop is Passed");
//		} else {
//			System.out.println("Failed");
//		}

		Thread.sleep(3000);
		driver.close();

	}

}
