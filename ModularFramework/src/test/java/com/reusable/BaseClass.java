package com.reusable;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.utilis.WebDriverManager;
import com.utilis.configUtils;

public class BaseClass {

    WebDriverManager driverManager;
    configUtils configUtils; // Utility for reading properties
    String currentWorkingDirectory;
    String browserType;
    String configFileName;
    Properties configProperty;

    @Test
    public void Launchbrowser() throws Exception {
        // Get the current working directory
        currentWorkingDirectory = System.getProperty("user.dir");
        
        // Path to config.properties
        configFileName = currentWorkingDirectory + "/src/test/resources/config.properties";
        
        // Initialize configUtils and read properties
        configUtils = new configUtils(); 
        configProperty = configUtils.readProperties(configFileName);
        
        // Fetch the browser type from config.properties
        browserType = configProperty.getProperty("browserType");
        
        // Initialize WebDriverManager and navigate to URL
        driverManager = new WebDriverManager("edge");
        driverManager.navigateToUrl();
     
    }
}
