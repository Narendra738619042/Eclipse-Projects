package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.pagefactory.ByChained;

public class Locaters {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver();
		//EdgeDriver driver = new EdgeDriver();
		//FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();

		
//		By element = new ByAll(By.name("username"), By.name("password"));
//		List<WebElement> user_pass_field = driver.findElements(element);
//		user_pass_field.get(0).sendKeys("Admin");
//		user_pass_field.get(1).sendKeys("admin123");
//		driver.findElement(By.cssSelector("button[type='submit']")).click();
//		Thread.sleep(2000);
		
		//ByChained Locators		
//		By element = new ByChained(By.className("orangehrm-login-form"), By.className("orangehrm-login-error"));
//		WebElement user_pass=driver.findElement(element);
//		Thread.sleep(2000);
//		
//		String text=user_pass.getText();
//		System.out.println(text);
//		driver.quit();
		
		//How does and & or operator works
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("(//button[@class='oxd-glass-button orangehrm-upgrade-button' or @type=\"button\"])[2]")).click();
		
//		driver.findElement(By.xpath("(//button[@class='oxd-glass-button orangehrm-upgrade-button' and @type=\"button\"])[2]")).click();
//driver.close();
		
		
	}

}
