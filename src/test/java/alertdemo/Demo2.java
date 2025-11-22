package alertdemo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();

		driver.switchTo().alert().accept();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
		driver.switchTo().alert().dismiss();

		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();

		Alert alert = driver.switchTo().alert();

		alert.sendKeys("Data");
		alert.accept();

		Thread.sleep(3000);
		driver.close();

	}

}
