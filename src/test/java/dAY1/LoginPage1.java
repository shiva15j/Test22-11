package dAY1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginPage1 {

	public static void main(String[] args) throws InterruptedException {

		// Setup
		WebDriver driver = new EdgeDriver();

		// launch browser
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		// Login_Code

		WebElement uname = driver.findElement(By.id("user-name"));
		uname.sendKeys("standard_user");

		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("password"));
		pswd.sendKeys("secret_sauce");

		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();
		Thread.sleep(3000);

		String expectedurl = "https://www.saucedemo.com/inventory.html";

		String actualurl = driver.getCurrentUrl();

		if (expectedurl.equals(actualurl)) {
			System.out.println("Login Sucess");
		}

//		driver.navigate().back();
//		Thread.sleep(1000);
//		driver.navigate().forward();
//		Thread.sleep(1000);
//		driver.navigate().refresh();

		// close browser
		Thread.sleep(3000);
		driver.close();

	}

}
