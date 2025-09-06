package SeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



// xpath: 
/*
 * name: name
 * cssSelector: type
 * class : className
 * id: id
 * text: text()
 */
public class XpathLocators {
	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(5000);

		//xpath with or & and operator 
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='oxd-input oxd-input--active' or @placeholder='Search']")));
//		element.sendKeys("Performance");
		//driver.findElement(By.xpath("//input[@placeholder='Search']")).clear();


		// xpath with text()
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//span[text()='Leave']")).click();
		//Thread.sleep(2000);		
//		Boolean value=driver.findElement(By.xpath("//*[text()='Punched Out']")).isDisplayed();
//		System.out.println(value);
		
		
		//Xpath with Contains()
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys("Admin");
		Thread.sleep(2000);
		
		//Xpath with starts-with()		
		driver.findElement(By.xpath("//input[starts-with(@placeholder, 'Sear')]")).sendKeys("Time");
		
		//parent/child/ancestor
		
		//div[@class="orangehrm-attendance-card-profile"]/parent::div
		//div[@class="orangehrm-attendance-card-profile"]/ancestor::div[1]
		//div[@class="orangehrm-attendance-card-profile"]/following::div[1] //
		//div[@class="orangehrm-attendance-card-profile"]/self::div // :- div representing the self tagname 
		//div[@class="orangehrm-attendance-card-profile"]/child::div[1]  // representing the child note
		//div[@class="orangehrm-attendance-card-profile"]/descendant::p[1] //representing the child note
		//div[@class="orangehrm-attendance-card-profile"]/descendant-or-self::p[1] //child to child xpath
		//div[@class="orangehrm-attendance-card-profile"]/preceding::p // above the parent node
		//div[@class="orangehrm-attendance-card-profile-record"]/preceding-sibling::div //find the sibling node of the child current 
		
		
		
		// Logout
		Thread.sleep(1000);
		driver.findElement(By.className("oxd-userdropdown-name")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();

		driver.quit();

	}

}
