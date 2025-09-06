package SeleniumPractice;

import java.time.Duration;




import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;


public class FramesORiFrames {
	public static <WebElementWait> void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		
		WebElement frame = driver.findElement(By.xpath(""));
		driver.switchTo().frame(frame);
		

		//frame1
		WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.name("mytext1")).sendKeys("Hello Testing");
		
		//frame2
		
		driver.switchTo().defaultContent();
		WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.name("mytext2")).sendKeys("Testing Hackers");
		
		//frame3
		
		driver.switchTo().defaultContent();
		WebElement frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.name("mytext3")).sendKeys("Testing Rocks");
		
		//iframe
		driver.switchTo().frame(0);		
		//Form 
		driver.findElement(By.xpath("//div[@class='bzfPab wFGF8'][1]")).click();
		driver.findElement(By.id("i21")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		//Dropdown 
//		WebElement dropdown = driver.findElement(By.xpath("//*[text()='Choose']"));		
//		Select dropdownVal = new Select(dropdown);		
//		dropdownVal.selectByValue("Yes");
//
		
		//Explicit wait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
		WebElement element=	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Choose']")));
		element.click();		
		WebElement Choose = driver.findElement(By.xpath("//*[text()='Choose']"));
			Choose.click();	
	}

}
