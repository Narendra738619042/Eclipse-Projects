package SeleniumPractice;

import java.time.Duration;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropDown {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement dropdown = driver.findElement(By.id("country"));
		Select dropdownval = new Select(dropdown);

		// selectByVisibleText()
		//dropdownval.selectByVisibleText("Germany");

		// selectByIndex()
		// dropdownval.selectByIndex(5);

		// selectByValue()
		 dropdownval.selectByValue("japan");

		driver.quit();

	}

}
