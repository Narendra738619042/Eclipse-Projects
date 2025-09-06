package PracticeExteranl;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavaScriptAlert {

	public static void main(String[] args) {
		
		WebDriver driver;
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.findElement(By.xpath("//input[@title='Sign in']")).click();
		Alert alert=driver.switchTo().alert();
		System.out.println(alert.getText());
		String text=alert.getText();
		
		
		if(text.equals("Please enter a valid user name")) {
			System.out.println("Correct Alert message..");
		}else {
			System.out.println("Incorrect Alert message");
		}
		
		alert.accept();
		
		driver.quit();
	}

}