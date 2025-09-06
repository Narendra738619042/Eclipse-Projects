package SeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class browserNavigation {
	public static void main(String[] args) {

		
		/*
		 * 1. driver.get(URL) → Directly opens the given URL from scratch (like typing a website address in a browser).
		 * 2. Use driver.get() when: You need to open a website fresh, resetting everything (like starting a new browsing session).
		 *  
		 * 1. ✅ driver.navigate().to(URL) → Navigates to a new URL without resetting the session, allowing forward/backward navigation.
		 * 2. Use driver.navigate().to() when: You are switching between pages in the same session (like clicking a link or using browser navigation buttons).
		 */
		WebDriver driver = new ChromeDriver();
		// driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.navigate().to("https://www.Google.com");

		// back
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.navigate().back();

		// forward
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.navigate().forward();

		// refresh
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.navigate().refresh();
		
		

	}

}
