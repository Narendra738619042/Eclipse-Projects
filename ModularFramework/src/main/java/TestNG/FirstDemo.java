package TestNG;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstDemo {

	@Test
	public void firstDemo() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.Google.com");
		driver.manage().window().maximize();
		Set<String> title = driver.getWindowHandles();
		System.out.println(title);
		driver.close();
	}

	@Test
	public void secondDemo() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.Google.com");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		System.out.println(title);
		driver.close();
	}

}
