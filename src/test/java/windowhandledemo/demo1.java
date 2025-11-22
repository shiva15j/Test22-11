package windowhandledemo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/windows");

		driver.manage().window().maximize();

		Thread.sleep(2000);

//		String wid = driver.getWindowHandle();
//		
//		System.out.println(wid);

		driver.findElement(By.linkText("Click Here")).click();

		Thread.sleep(3000);

		Set<String> wid = driver.getWindowHandles(); // wid = 2

		// wid = list
		// wid1= index(0);
		// wid2= index(1);
		List<String> windowlist = new ArrayList<String>(wid);

		String pwid = windowlist.get(0);

		String cwid = windowlist.get(1);

		driver.switchTo().window(pwid);

		Thread.sleep(3000);

		driver.switchTo().window(cwid);

		Thread.sleep(2000);
		driver.quit();

	}

}
