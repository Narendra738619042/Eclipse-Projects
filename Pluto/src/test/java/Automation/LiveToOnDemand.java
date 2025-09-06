package Automation;

import java.awt.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.monte.screenrecorder.ScreenRecorder;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.FormatKeys.FrameRateKey;
import static org.monte.media.VideoFormatKeys.*;
import static org.monte.media.VideoFormatKeys.QualityKey;
import org.monte.media.Format;
import org.monte.media.FormatKeys;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;
import static org.monte.media.VideoFormatKeys.*;

public class LiveToOnDemand extends Reprting {
    public WebDriver driver;
    public ScreenRecorder screenRecorder;

    @BeforeClass
    public void PreConditions() throws IOException, AWTException {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2); // Disable notifications
        prefs.put("profile.default_content_setting_values.popups", 2); // Disable popups
        options.setExperimentalOption("prefs", prefs);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        GraphicsConfiguration gc = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice()
                .getDefaultConfiguration();
        Rectangle captureArea = gc.getBounds();
        File movieFolder = new File(System.getProperty("user.home"), "Videos");
        screenRecorder = new ScreenRecorder(gc, captureArea,
                new Format(MediaTypeKey, FormatKeys.MediaType.FILE, MimeTypeKey, MIME_QUICKTIME),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_QUICKTIME_ANIMATION, CompressorNameKey,
                        ENCODING_QUICKTIME_ANIMATION, DepthKey, 24, FrameRateKey, Rational.valueOf(30), QualityKey,
                        0.5f, KeyFrameIntervalKey, 30 * 60),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black", FrameRateKey, Rational.valueOf(30)),
                null, movieFolder);
        screenRecorder.start();
        System.out.println("Recording started...");

    }

    @Test
    public void CategoryChange() throws InterruptedException, IOException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://app-web.preprd.pluto.tv/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='l1-on-demand-atc']")));
        driver.findElement(
                        By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']"))
                .click();
        driver.findElement(By.xpath("//a[@class='l1-on-demand-atc']")).click();
        wait.until(ExpectedConditions
                .presenceOfElementLocated(By.xpath("(//span[@class='text-holder' and text()='Drama'])")));

        WebElement element = driver.findElement(By.xpath("(//span[@class='text-holder' and text()='Drama'])"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        // WebElement element =
        // driver.findElement(By.xpath("(//span[@class='text-holder' and
        // text()='Drama'])"));
        // scrollElementByPixels(driver, element, 100, 200); // Scroll right by 100
        // pixels and down by 200 pixels
        // JavascriptExecutor js = (JavascriptExecutor) driver;
        // js.executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//span[@class='text-holder' and text()='Drama'])")).click();
        long launchInTime = System.currentTimeMillis();
        waitForPageLoad(driver);
        long launchOutTime = System.currentTimeMillis();
        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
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