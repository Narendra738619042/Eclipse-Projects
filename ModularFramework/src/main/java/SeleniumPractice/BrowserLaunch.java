package SeleniumPractice;

import java.time.Duration;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrowserLaunch {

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
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		
		// Relative xpath (above, below, toLeftOf(), toRightOf(), near)
//		WebElement pieChart = driver.findElement(By.className("oxd-pie-chart"));
//		WebElement relativeElement = driver.findElement(RelativeLocator.with(By.tagName("div")).below(pieChart));
//		String empDistribution = relativeElement.getText();
//		System.out.println(empDistribution);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement pieChart = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-pie-chart")));
		WebElement relativeElement = driver.findElement(RelativeLocator.with(By.tagName("div")).below(pieChart));
		String empDistribution = relativeElement.getText();
		System.out.println(empDistribution);

		
		//Logout
		driver.findElement(By.className("oxd-userdropdown-name")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		//driver.findElement(By.linkText("Logout")).click();
		driver.close();
	}

}
