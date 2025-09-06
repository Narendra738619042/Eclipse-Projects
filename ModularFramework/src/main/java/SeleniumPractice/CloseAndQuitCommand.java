package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseAndQuitCommand {
	public static void main(String[] args)  throws InterruptedException {
		
		//driver.close()
		// 1.closes the current browser window that the driver is controlling 
		// 2. if the current window is the open window, it  also quit the driver
		// 3.  if there is are multiple browser windows, it only closes the current window and continues to run
		
	// driver.quit()
		// 1. closes all browser windows opended by the driver instance
		// 2. ends the webdriver session 
		// 3. should be used when you are done with the webdriver instance and Want to clean up resource
		
		ChromeDriver driver =new ChromeDriver();
		//get(urL)
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		String windowHandle =driver.getWindowHandle();
		System.out.println(windowHandle);
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		driver.close(); //example in a window we opened 5 tabs if i was in 2nd tab. close method after performing it will close the current tab and remaining tabs still open state
		//driver.quit(); // its state that in a window it doesn't matter how many tabs are there it will directly terminate the all tabs
		
	}

}
