package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testngdemo {
	WebDriver driver;

	@BeforeMethod
	public void Login() throws InterruptedException {
		// Setup
		driver = new ChromeDriver();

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

	}

	@Test(priority = 2)
	public void add_to_cart() throws InterruptedException {

		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();

		Thread.sleep(2000);

		WebElement link = driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div"));

		Assert.assertTrue(link.isDisplayed(), "Product not addded to the");

	}

	@Test(priority = 3)
	public void remove_from_cart() throws InterruptedException {

		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("remove-sauce-labs-backpack")).click();

	}

	@Test(priority = 1)
	public void filter_price_low_to_high() {

		WebElement ele = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));

		Select drp = new Select(ele);

		drp.selectByValue("lohi");

	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		// close browser
		Thread.sleep(3000);
		driver.close();
	}

}
