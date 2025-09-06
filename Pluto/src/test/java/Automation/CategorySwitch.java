package Automation;


import org.monte.media.Format;
import org.monte.media.FormatKeys;
import org.monte.media.math.Rational;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.monte.screenrecorder.ScreenRecorder;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.FormatKeys.FrameRateKey;
import static org.monte.media.VideoFormatKeys.*;
import static org.monte.media.VideoFormatKeys.QualityKey;

public class CategorySwitch extends Reprting {

    public RemoteWebDriver driver;
    public ScreenRecorder screenRecorder;
    public static WebDriverWait wait;

    @BeforeClass
    public void PreConditions() throws IOException, AWTException {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2); // Disable notifications
        prefs.put("profile.default_content_setting_values.popups", 2); // Disable popups
        options.setExperimentalOption("prefs", prefs);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        GraphicsConfiguration gc = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDefaultConfiguration();
        Rectangle captureArea = gc.getBounds();
        File movieFolder = new File(System.getProperty("user.home"), "Videos");
        screenRecorder = new ScreenRecorder(gc, captureArea, new Format(MediaTypeKey, FormatKeys.MediaType.FILE, MimeTypeKey, MIME_QUICKTIME), new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_QUICKTIME_ANIMATION, CompressorNameKey, ENCODING_QUICKTIME_ANIMATION, DepthKey, 24, FrameRateKey, Rational.valueOf(30), QualityKey, 0.5f, KeyFrameIntervalKey, 30 * 60), new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black", FrameRateKey, Rational.valueOf(30)), null, movieFolder);
        screenRecorder.start();
        System.out.println("Recording started...");

    }

    @Test
    public void Categoryswitch() throws InterruptedException, IOException {
        screenRecorder.start();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://app-web.preprd.pluto.tv/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Sign In")));
        driver.findElement(By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']")).click();

        WebElement element = driver.findElement(By.xpath("//span[text()='Movies']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        Actions actions = new Actions(driver);
        WebElement Comedy = driver.findElement(By.xpath("//span[text()='Comedy']"));
        actions.moveToElement(Comedy).click().build().perform();
        long launchInTime = System.currentTimeMillis();
        waitForPageLoad(driver);
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(@aria-label,'Account, signed in')]")));
        long launchOutTime = System.currentTimeMillis();
        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
        driver.findElement(By.xpath("//a[@class='l1-on-demand-atc']")).click();
        screenRecorder.stop();
        driver.quit();
    }
    public static void waitForPageLoad(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;
        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
    }

    @AfterClass
    public void stopRecording() throws Exception {
        if (screenRecorder != null) {
            screenRecorder.stop();
            System.out.println("Recording stopped. File saved to: " + screenRecorder.getCreatedMovieFiles());
        }
    }

}