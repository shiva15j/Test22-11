package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo {

	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();

		// browser launce

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
		driver.close();
	}

	@Test
	public void Login() throws InterruptedException {

		WebElement uname = driver.findElement(By.id("user-name"));

		uname.sendKeys("standard_user");
		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("password"));

		pswd.sendKeys("secret_sauce");
		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();

		Thread.sleep(2000);

		String expectedurl = "https://www.saucedemo.com/inventoryss.html";

		String actualurl = driver.getCurrentUrl();

		// verify

//	if(expectedurl.equals(actualurl)) {
//		System.out.println("Login Sucessfull");
//	}
//	else {
//		System.out.println("Invalid");
//	}

		// assertion

		Assert.assertEquals(expectedurl, actualurl, "Login Fail");

		System.out.println("Login Pass");
	}
	
	
	
	
	

}
