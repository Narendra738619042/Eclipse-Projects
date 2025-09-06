/*
1.length();

Can you explain how the length() method works and provide a real-world scenario where you might use it in a Selenium test script?

public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        
        WebElement element = driver.findElement(By.id("dynamicTextField"));
        String text = element.getText();
        if (text.length() < 100) {
            System.out.println("Text length is less than 100 characters");
        }
        
        driver.quit();
    }
}


2. concat()
How can the concat() method help in forming dynamic XPath or CSS selectors in Selenium?

public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        String baseURL = "https://example.com/search?q=";
        String query = "Selenium";
        String fullURL = baseURL.concat(query);
        
        driver.get(fullURL);
        System.out.println("Navigated to URL: " + fullURL);
        
        driver.quit();
    }
}


3. trim()
Why is the trim() method important when working with web elements' text in Selenium tests?
public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        
        WebElement element = driver.findElement(By.id("username"));
        String actualText = element.getText().trim();
        String expectedText = "user123";
        
        if (actualText.equals(expectedText)) {
            System.out.println("Username matches!");
        }
        
        driver.quit();
    }
}


Can you provide a code example where you use the trim() method to validate text on a webpage?

4. charAt()
How might you use the charAt() method to validate specific characters in a string obtained from a web element in Selenium?

public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        
        WebElement element = driver.findElement(By.id("username"));
        String username = element.getText();
        
        if (username.charAt(0) == 'u') {
            System.out.println("Username starts with 'u'");
        }
        
        driver.quit();
    }
}


5. replace()
Give an example of using the replace() method to manipulate a string before using it in a Selenium test case.

public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        
        WebElement element = driver.findElement(By.id("welcomeMessage"));
        String template = element.getText();
        
        String username = "John";
        String personalizedMessage = template.replace("{username}", username);
        
        System.out.println("Personalized message: " + personalizedMessage);
        
        driver.quit();
    }
}


6. substring()
How would you use the substring() method to extract part of a string and use it in a Selenium test validation?
public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        
        WebElement element = driver.findElement(By.id("dateField"));
        String date = element.getText();
        
        String month = date.substring(0, 2);
        String day = date.substring(3, 5);
        String year = date.substring(6);
        
        System.out.println("Month: " + month + ", Day: " + day + ", Year: " + year);
        
        driver.quit();
    }
}


**7. toUpperCase() and toLowerCase()
Why might you need to use toUpperCase() or toLowerCase() in string comparisons in Selenium tests?



public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        
        WebElement element = driver.findElement(By.id("category"));
        String category = element.getText().toUpperCase();
        
        if (category.equals("TECHNOLOGY")) {
            System.out.println("Category is Technology");
        }
        
        driver.quit();
    }
}


8. split()
How would you use the split() method to handle a web element that returns multiple values in a single string, and how would you validate each value in a Selenium test?


public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        
        WebElement element = driver.findElement(By.id("tagList"));
        String tags = element.getText();
        String[] tagArray = tags.split(", ");
        
        for (String tag : tagArray) {
            System.out.println("Tag: " + tag);
        }
        
        driver.quit();
    }
}

General Questions
Can you walk us through a test case where you used multiple string methods to validate data on a web page?

How do you handle dynamic content on web pages using string methods in your Selenium tests?

What are the best practices for managing and manipulating strings in Selenium test automation?

*/