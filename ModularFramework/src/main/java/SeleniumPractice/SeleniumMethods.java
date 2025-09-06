package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class SeleniumMethods {
	public static void main(String[] args) throws InterruptedException {

		/*
		 * isDisplayed() = it return a boolean values true if the element is visible and false in either case. 
		 * isSelected() = it return a boolean values as true if the web element is selected and false if it is not selected. 
		 * isEnabled() = it returnt a boolean values true if the element is enabled and false in eithe case.
		 */

		WebDriver driver = new ChromeDriver();
		// driver.get("https://letcode.in/radio");
		driver.get("https://opensource-demo.orangehrmlive.com/");

		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		  // isDisplayed() 
		  WebElement text =
		  driver.findElement(By.xpath("//*[text()='Radio & Checkbox']"));
		  System.out.println("Radio & Checkbox text  --->  " + text.isDisplayed());
		  
		  // isSelected() Thread.sleep(2000); 
		  WebElement bar =
		   
		  driver.findElement(By.id("notfoo"));
		  System.out.println("Radio button is Selected -- " + bar.isSelected());
		  
		  WebElement Remember =
		  driver.findElement(By.xpath("//*[text()=' Remember me ']"));
		  System.out.println("Remember me checkbox -- "+ Remember.isSelected());
		  
		 
//		// isEnabled()
//		WebElement Login = driver.findElement(By.xpath("//*[text()=' Login ']"));
//		System.out.println("Login button is Enabled -- > " + Login.isEnabled());
//
		driver.quit();

	}

}
