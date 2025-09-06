package com.utilis;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.reusable.BaseClass;

public class Validation extends WebDriverManager {
    public Validation(String browserType) {
		super(browserType);
	}

	WebDriver driver;

    @Test
    // Validate the Home Element
    public void validateHomeElement() {
        try {
            // Find the element with XPath
            WebElement element = driver.findElement(By.xpath("//*[normalize-space(text())='Contact us']"));

            // Assert that the element is not null
            Assert.assertNotNull(element, "The 'Contact us' element was not found!");

            // Assert that the element's text matches the expected value
            Assert.assertEquals(element.getText(), "Contact us", "The text of the element is incorrect!");

            // Print element details
            System.out.println("Element found with text: " + element.getText());

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("An exception occurred while validating the element: " + e.getMessage());
        }
    }
}
