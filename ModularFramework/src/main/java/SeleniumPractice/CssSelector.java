package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
	public static void main(String[] args) throws InterruptedException {

		// cssSelector with ID
		//CSS: Casecasting style sheet ->>  Cssselector=(tagname#id) it will work without tagname also
		
		//cssSelector with ClassName
		// its combination of tag & className css=tag.classname - >> input.btn_action or input.btn.action.button
		
		//cssSelector with Attribute
		// its combination of tabname & attribute css=tagname[attribute='value'] - >> css=input[placeholder='Username']
		
		
		ChromeDriver driver= new ChromeDriver();
		//EdgeDriver driver = new EdgeDriver();
		//FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("input#login-button")).click();
		driver.quit();

	}

}
