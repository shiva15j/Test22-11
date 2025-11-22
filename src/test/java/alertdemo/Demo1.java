package alertdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();

		driver.get("https://demoblaze.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[1]/div/div")).click();

		Thread.sleep(3000);
		driver.findElement(By.linkText("Add to cart")).click();

		// Write your own code here

		Thread.sleep(3000);
		driver.close();
	}

}
