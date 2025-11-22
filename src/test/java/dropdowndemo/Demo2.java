package dropdowndemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/dropdown");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		WebElement ele = driver.findElement(By.id("dropdown"));

		Select drp = new Select(ele);

		drp.selectByValue("2");

		Thread.sleep(3000);
		driver.close();

	}

}
