package SeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicWebelement {
	public static void main(String[] args) {
		
		/*
		 * 1.what are Dynamic webelements ? 
		 * Answer: Web Elements who's attribute values keep Changing.
		 * 
		 * 2.Handling Dynamic WebElement
		 * Answer: a. Using Contains: //button[contains(@id,'value')] --> •	//tagname[contains(@attribute, ‘value’)]
		 * 		   b. Using Start-with: //button[Start-with(id,'value']
		 * 		   c. using xpath-axes: //tagname[@attribute='value']/descendent::button 
		 * 		   D. Using text() :  // tagname[contains(text(),'value')]
		 */
		
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
	
	driver.findElement(By.id("//button[contains(@id,'u_0_5_')]")).click();
	}

}
