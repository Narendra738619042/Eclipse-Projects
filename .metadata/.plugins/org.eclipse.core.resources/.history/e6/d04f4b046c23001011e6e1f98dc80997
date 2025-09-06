
package SeleniumPractice;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class CommonMethodTest {
	public static void main(String[] args) throws InterruptedException{
		
		//Gets Methods
		//get(url): open a specified url in a browser
		//getTitle(): Return the title of the current page
		//getCurrentUrl(): Return the URL of the current page
		//getPageSource(): Return the source code of the current page
		//get.windowhandle(): it is used to return the handle of the currently active window
		//get.windowhandles(): This method is used to handles of the all opended windows
		
		ChromeDriver driver =new ChromeDriver();
		//get(urL)
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//getTitle()
		String title=driver.getTitle();
		System.out.println(title);
		
		//getCurrentURL()
		String currenturl =driver.getCurrentUrl();
		System.out.println(currenturl);
		
		//getPageSource()
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);
		
		//getWindowHandle()
		String windowHandle =driver.getWindowHandle();
		System.out.println(windowHandle);
		
		//getWindowHandles()
		Set<String> windowHandles = driver.getWindowHandles();
		System.out.println(windowHandles);
		
		driver.quit();
	}

}
