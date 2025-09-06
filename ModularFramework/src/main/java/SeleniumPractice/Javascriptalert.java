package SeleniumPractice;

import org.openqa.selenium.Alert;


import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascriptalert {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
      //  driver.manage().window().maximize();

        // Simple alert
//       driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
//        Thread.sleep(3000);
        
//       Alert jsAlert = driver.switchTo().alert();
//        System.out.println("Alert Text: " + jsAlert.getText());
//        jsAlert.accept();
        
        
        

      //   (or)
        
        
//        try {
//            // Wait for the alert and interact with it
//            Alert alert = driver.switchTo().alert(); // Switch to the alert
//            System.out.println("Alert Text: " + alert.getText()); // Print the alert text
//            alert.accept(); // Accept the alert (Close it)
//        } catch (NoAlertPresentException e) {
//            System.out.println("No alert is present.");
//        }

        
//         Confirmation alert
//        driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
//        driver.switchTo().alert().dismiss();
        
        //Prompt Alert
        driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
        Alert jsAlert =driver.switchTo().alert();
        jsAlert.sendKeys("Narendra");
        System.out.println(jsAlert);
        jsAlert.accept();
        
        
        // Add additional logic as needed
        //driver.quit(); // Close the browser
    }
}
