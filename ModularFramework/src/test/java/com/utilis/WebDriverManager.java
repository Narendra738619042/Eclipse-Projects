package com.utilis;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class WebDriverManager {

	private WebDriver driver;

	// Constructor to handle browser type
	public WebDriverManager(String browserType) {
		if (browserType.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browserType.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			throw new IllegalArgumentException("Unsupported browser type: " + browserType);
		}
		driver.manage().window().maximize();
	}

	// Method to navigate to URL//*[text()=' Home']
	public void navigateToUrl() {
		if (driver != null) {
			driver.get("https://www.automationexercise.com/");
		} else {
			System.out.println("WebDriver is not initialized.");
		}
	}
	
	
}
