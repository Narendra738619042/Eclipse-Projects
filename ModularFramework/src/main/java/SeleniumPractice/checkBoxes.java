package SeleniumPractice;

import org.openqa.selenium.chrome.ChromeDriver;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class checkBoxes {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();
		
		//radio buttons
		//driver.findElement(By.id("male")).click();
		
		WebElement Checkbox = driver.findElement(By.id("monday"));
		Checkbox.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		//isSelected Method
		Boolean Checkboxes = Checkbox.isSelected();
		System.out.println(Checkboxes);
		if (Checkboxes == true) {

			Checkbox.click();
		}
		
		
		
		

	}
}
