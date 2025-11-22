package checkboxes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/checkboxes");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		List<WebElement> ele = driver.findElements(By.xpath("//input[@type='checkbox']"));

		for (WebElement chk : ele) {
//			if (!chk.isSelected()) {

				Thread.sleep(4000);
				chk.click();
			//}

		}

		Thread.sleep(3000);
		driver.close();

	}

}
