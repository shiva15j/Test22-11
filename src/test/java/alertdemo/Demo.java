package alertdemo;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) throws Exception {
//
//		ScreenRecorderUtil.startRecord("main");
//		Thread.sleep(2000);

		ScreenRecorderUtil.startRecord("main");

		Thread.sleep(2000);

		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();

		driver.switchTo().alert().accept();

		TakesScreenshot sc = ((TakesScreenshot) driver);
		File src = sc.getScreenshotAs(OutputType.FILE);
		File f2 = new File("C:\\fileupload\\Accept.png");
		FileUtils.copyFile(src, f2);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();

		driver.switchTo().alert().dismiss();

		Thread.sleep(2000);

		TakesScreenshot sc1 = ((TakesScreenshot) driver);
		File src1 = sc1.getScreenshotAs(OutputType.FILE);
		File f21 = new File("C:\\fileupload\\Dismiss.png");
		FileUtils.copyFile(src1, f21);

		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();

		Alert alert = driver.switchTo().alert();

		alert.sendKeys("Data");
		alert.accept();

		TakesScreenshot sc2 = ((TakesScreenshot) driver);
		File src2 = sc2.getScreenshotAs(OutputType.FILE);
		File f22 = new File("C:\\fileupload\\NewSS.png");
		FileUtils.copyFile(src2, f22);

		Thread.sleep(3000);
		driver.close();
		ScreenRecorderUtil.stopRecord();
	}

}
