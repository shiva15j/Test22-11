package dropdowndemo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Demo3 {

	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://blazedemo.com/");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		WebElement ele = driver.findElement(By.name("fromPort"));

		Select departdrop = new Select(ele);

		departdrop.selectByValue("Portland");

		Thread.sleep(2000);

		// departdrop.selectByValue("Mexico City");

		WebElement ele1 = driver.findElement(By.name("toPort"));

		Select destdrop = new Select(ele1);

		destdrop.selectByValue("London");

		Thread.sleep(2000);

		driver.findElement(By.xpath("/html/body/div[3]/form/div/input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr[1]/td[1]/input")).click();

		Thread.sleep(2000);

		WebElement credit = driver.findElement(By.id("creditCardMonth"));

		credit.clear();

		credit.sendKeys("19387");

		Thread.sleep(2000);

		TakesScreenshot sc = ((TakesScreenshot) driver);
		File src = sc.getScreenshotAs(OutputType.FILE);
		File f2 = new File("C:\\screenshot\\sss.png");
		FileUtils.copyFile(src, f2);

		// write your own code

		Thread.sleep(3000);
		driver.close();

	}

}
