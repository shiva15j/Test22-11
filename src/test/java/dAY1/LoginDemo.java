package dAY1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class LoginDemo {

	public  void Login_Chrome() throws InterruptedException {

		// Browser instance

		WebDriver driver = new ChromeDriver();

		// browser launce

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		WebElement uname = driver.findElement(By.id("user-name"));

		uname.sendKeys("standard_user");
		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("password"));

		pswd.sendKeys("secret_sauce");
		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();

		Thread.sleep(2000);
		
		
		String expectedurl="https://www.saucedemo.com/inventory.html";
		
		String actualurl=driver.getCurrentUrl();
		
		//verify
		
//		if(expectedurl.equals(actualurl)) {
//			System.out.println("Login Sucessfull");
//		}
//		else {
//			System.out.println("Invalid");
//		}
		
		
		//assertion
		
		Assert.assertEquals(expectedurl, actualurl,"Login Fail");
		
		System.out.println("Login Pass");
		Thread.sleep(2000);
		driver.close();

	}
	
	public  void Login_FireFox() throws InterruptedException {

		// Browser instance

		WebDriver driver = new FirefoxDriver();

		// browser launce

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		WebElement uname = driver.findElement(By.id("user-name"));

		uname.sendKeys("standard_user");
		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("password"));

		pswd.sendKeys("secret_sauce");
		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();

		Thread.sleep(2000);
		
		
		String expectedurl="https://www.saucedemo.com/inventory.html";
		
		String actualurl=driver.getCurrentUrl();
		
		//verify
		
//		if(expectedurl.equals(actualurl)) {
//			System.out.println("Login Sucessfull");
//		}
//		else {
//			System.out.println("Invalid");
//		}
		
		
		//assertion
		
		Assert.assertEquals(expectedurl, actualurl,"Login Fail");
		
		System.out.println("Login Pass");
		Thread.sleep(2000);
		driver.close();

	}
	
	public  void Login_Edge() throws InterruptedException {

		// Browser instance

		WebDriver driver = new EdgeDriver();

		// browser launce

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		WebElement uname = driver.findElement(By.id("user-name"));

		uname.sendKeys("standard_user");
		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("password"));

		pswd.sendKeys("secret_sauce");
		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();

		Thread.sleep(2000);
		
		
		String expectedurl="https://www.saucedemo.com/inventory.html";
		
		String actualurl=driver.getCurrentUrl();
		
		//verify
		
//		if(expectedurl.equals(actualurl)) {
//			System.out.println("Login Sucessfull");
//		}
//		else {
//			System.out.println("Invalid");
//		}
		
		
		//assertion
		
		Assert.assertEquals(expectedurl, actualurl,"Login Fail");
		
		System.out.println("Login Pass");
		Thread.sleep(2000);
		driver.close();

	}

}
