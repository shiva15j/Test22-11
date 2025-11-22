package checkboxes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo3 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://demo.nopcommerce.com/build-your-own-computer");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		List<WebElement> ele = driver.findElements(By.xpath("//input[@type='checkbox' and @name='product_attribute_5']"));

		for (WebElement chk : ele) {
			Thread.sleep(2000);
			chk.click();
		}

		Thread.sleep(3000);
		driver.close();

	}

}
