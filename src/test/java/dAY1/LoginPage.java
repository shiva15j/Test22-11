package dAY1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

	public static void main(String[] args) throws InterruptedException {

		// browser setup
		WebDriver driver = new ChromeDriver();

		// launch browser
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		// logincode

		WebElement username = driver.findElement(By.id("user-name"));

		username.sendKeys("standard_user");

		Thread.sleep(2000);

		WebElement password = driver.findElement(By.id("password"));

		password.sendKeys("secret_sauce");

		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2000);
		// Verifcation
		String expectedurl = "https://www.saucedemo.com/inventory.html";

		String actualurl = driver.getCurrentUrl();

		if (expectedurl.equals(actualurl)) {
			System.out.println("User Logged in Successfully");
		} else {
			System.out.println("Invalid Credentails");
		}
//
//		driver.navigate().back();
//
//		Thread.sleep(2000);
//
//		driver.navigate().forward();
//
//		Thread.sleep(2000);
//
//		driver.navigate().refresh();

		// browserclose
		Thread.sleep(3000);
		driver.close();

	}

}
