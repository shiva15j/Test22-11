package windowhandledemo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) throws InterruptedException {

		// Setup

		WebDriver driver = new ChromeDriver();

		// I want to open a url

		// Maximize

		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// to wait for 3 seconds

		Thread.sleep(5000);

//		String winowid = driver.getWindowHandle();
//
//		System.out.println(winowid);

		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Thread.sleep(5000);

		// getWindowhandles :- 2 id >>> windowid
		Set<String> windwoid = driver.getWindowHandles();

		// List >>> windowid
		List<String> windowlist = new ArrayList<String>(windwoid);

		String pwindow = windowlist.get(0);

		String cwindow = windowlist.get(1);

		driver.switchTo().window(pwindow);

		// close the browser
		Thread.sleep(3000);
		driver.quit();

	}

}
