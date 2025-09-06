package SeleniumPractice;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsInSelenium {
	public static void main(String[] args) throws InterruptedException {
/*
 * Implicitwait():  1. Implicit Wait applies globally across the script, meaning it waits for every element uniformly. 
 * 2. Implicit Wait adds delay across all elements, so using a long duration can slow your test suite.
 * 3. Implicit Wait is non-blocking and doesn't wait for the entire duration. 
 * But it doesn’t wait for specific conditions like visibility or interactivity. 
 * Example: You open an e-commerce website, but due to slow internet, product images load late. 
 * Instead of failing immediately, Selenium waits for the elements to appear before interacting	
 * Syntax: driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 * 	
 * Explicitwait() : 1. Explicit Wait allows you to wait for a specific element condition, making it ideal for elements that appear late.
 * 2. Avoid unneccessary waiting by checking conditions dynamically.
 * 3. prevent Errors:  reduce NoSuchElementExceptions or ElementNotInteractbleException error
 * 4. Each element may require a different wait condition, increasing maintance effort.
 * 5. Need to be implemented for each elememt separately, unlike Implicit wait.
 * Example: You’re logging into a banking portal. After entering your credentials, a “Login Successful” message appears only after authentication. 
 * Selenium can explicitly wait for this message before continuing.
 * Syntax: WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 * WebElement element= wait.until(ExceptedConditon.visibilityOfElementLocated(By.id("//*[text()=' Login ']"));
 * element.click();
 * 
 * Fluent wait() : 1. Fluent Wait offers customized polling intervals, ensuring that checks happen at regular intervals instead of waiting passively. 
 * 2. It waits only as long as needed, saving the text execution time if the element is appears sooner.
 * 3. Unlike Explicit wait, it checks at defined intervals, reducing unnecessary wait time.
 * 4. Requried writing more code as compared to Explicit wait, making it harder for beginners.
 * 5. Continues polling may slightly increases unneccessary CPU & Memory usage, affecting performance
 * 6. if the polling is set too frequently, it can unneccessary overloaded the webDriver, causing slowe text execution.
 * Example: You’re waiting for a pizza delivery tracker to update from "Preparing" to "Out for Delivery." 
 * Instead of waiting a fixed amount of time, Selenium checks every few seconds to see if the status has changed.
 * 
 * Thread.sleep(milliseconds) is a hard pause that stops execution for a fixed duration. 
 * Unlike waits, it doesn't check for conditions—it simply forces the program to wait no matter what.
 * (won't be preferable to use in selenium becoz in few scenarios. we given 5 sec wait to interact web element but it interacted within 2 seconds, 
 * at the time browser still wait for the reaminig sec to completed it. then it will move next slide (or) scenario.
 * 
 * Example: If a Selenium test fails randomly, adding a Thread.sleep() 
 * before critical steps can help diagnose whether timing issues are causing failures.
 */
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
//		
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(1));
//		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));
//		element.click();
		
		//Thread.sleep() : we given 5 sec wait to interact web element but it interacted within 2 seconds, at the time browser still wait for the reaminig sec to completed it.
		Thread.sleep(20);
		
		//implicitWait(): webdriver wait for specified amount of time before throwing a NoSuchElementException if an element is not immediately avaialble.
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		
		//ExplicitWait()
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
//	WebElement element=	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Login']")));
//	element.click();		
//		WebElement Login = driver.findElement(By.xpath("//*[text()=' Login ']"));
//		System.out.println("Login button is Enabled -- > " + element.isEnabled());
//		
		
		//Fluent Wait

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
		.withTimeout(Duration.ofSeconds(30))
		.pollingEvery(Duration.ofSeconds(5))
		.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Login']")));

		
		WebElement element = wait.until(new Function<WebDriver, WebElement>()
				{
			public WebElement apply(WebDriver WebDriver) 
			{
				return WebDriver.findElement(By.xpath("//*[text()=' Login ']"));
			}
		});
		element.click();
		System.out.println("Element is Clicked");
		
		
		driver.quit();
		
	}

}
