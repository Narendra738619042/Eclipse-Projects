package Automation;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.monte.screenrecorder.ScreenRecorder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.monte.media.Format;
import org.monte.media.math.Rational;
import static org.monte.media.VideoFormatKeys.*;

public class RunnerLATAM extends Reprting {
    private WebDriver driver;
    private WebDriverWait wait;
    private ScreenRecorder screenRecorder;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @BeforeClass
    public void startRecording() throws Exception {
        GraphicsConfiguration gc = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice()
                .getDefaultConfiguration();
        Rectangle captureArea = gc.getBounds();
        File movieFolder = new File(System.getProperty("user.home"), "Videos");
        screenRecorder = new ScreenRecorder(gc, captureArea,
                new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_QUICKTIME),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_QUICKTIME_ANIMATION, CompressorNameKey,
                        ENCODING_QUICKTIME_ANIMATION, DepthKey, 24, FrameRateKey, Rational.valueOf(30), QualityKey,
                        0.5f, KeyFrameIntervalKey, 30 * 60),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black", FrameRateKey, Rational.valueOf(30)),
                null, movieFolder);
        screenRecorder.start();
        System.out.println("Recording started...");
    }

    @Test(priority = 1)
    public void appLaunchTime() throws Exception {
        startRecording();
        setup();
        long startTime = System.currentTimeMillis();
        driver.get("https://app-web.preprd.pluto.tv/");
        long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
        driver.manage().window().maximize();
        System.out.println("App launch time: " + loadTime + " milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + loadTime + " milliseconds");
        stopRecording();
        driver.quit();
    }

    @Test(priority = 2)

    public void Search() throws InterruptedException, IOException {
        screenRecorder.start();
        setup();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://app-web.preprd.pluto.tv/");
        driver.manage().window().maximize();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Buscar")));
        //driver.findElement(By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']")).click();
        driver.findElement(By.xpath("(//a[@aria-label='Buscar'])[1]")).click();
        driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Matlock");
        long launchInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;
        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        long launchOutTime = System.currentTimeMillis();
        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
        screenRecorder.stop();
        driver.quit();
    }

    @Test(priority = 3)

    public void LiveCategoryswitch() throws InterruptedException, IOException {
        screenRecorder.start();
        setup();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://app-web.preprd.pluto.tv/");
        driver.manage().window().maximize();
        //driver.findElement(By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']")).click();

        WebElement element = driver.findElement(By.xpath("//span[text()='Pluto TV']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        Actions actions = new Actions(driver);
        WebElement Series = driver.findElement(By.xpath("//span[text()='Series']"));
        actions.moveToElement(Series).click().build().perform();

        long launchInTime = System.currentTimeMillis();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;
        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        long launchOutTime = System.currentTimeMillis();


        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
        screenRecorder.stop();
        driver.quit();
    }

    @Test(priority = 4)

    public void LiveChannelChange() throws InterruptedException, IOException {
        screenRecorder.start();
        setup();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://app-web.preprd.pluto.tv/");
        driver.manage().window().maximize();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='l1-live-tv-atc current']")));

        // driver.findElement(By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']")).click();

        WebElement element = driver.findElement(By.xpath("//span[text()='Pluto TV']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.sendKeys(Keys.ARROW_UP).click().sendKeys("//div[@aria-label='Descubriendo Pluto TV']").build()
                .perform();

        long launchInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;
        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        long launchOutTime = System.currentTimeMillis();
        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
        screenRecorder.stop();
        //driver.quit();
    }

    @Test(priority = 5)

    public void VODCategoryswitch() throws InterruptedException, IOException {
        screenRecorder.start();
        setup();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://app-web.preprd.pluto.tv/");
//        driver.findElement(
//                        By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']"))
//                .click();

        driver.findElement(By.xpath("(//span[text()='On Demand'])[1]")).click();
        WebElement element = driver.findElement(By.xpath("(//span[text()='Películas'])[1]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        Actions actions = new Actions(driver);
        WebElement Retro = driver.findElement(By.xpath("(//span[text()='Retro'])[1]"));
        actions.moveToElement(Retro).click().build().perform();

        long launchInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;
        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        long launchOutTime = System.currentTimeMillis();

        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
        screenRecorder.stop();
        driver.quit();
    }

    @Test(priority = 6)

    public void OnDemand() throws InterruptedException, IOException {
        screenRecorder.start();
        setup();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://app-web.preprd.pluto.tv/");
        driver.manage().window().maximize();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("On Demand")));
//        driver.findElement(
//                        By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']"))
//                .click();
        driver.findElement(By.xpath("(//a[@aria-label='On Demand'])[1]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Detalles']")));
        driver.findElement(By.xpath("//span[text()='Detalles']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Ver Ahora']")));

        Actions actions = new Actions(driver);
        WebElement VerAhora = driver.findElement(By.xpath("//span[text()='Ver Ahora']"));
        actions.moveToElement(VerAhora).click().build().perform();

        long launchInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;
        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        long launchOutTime = System.currentTimeMillis();
        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
        screenRecorder.stop();
        //driver.quit();
    }

    @Test(priority=7)

    public void signin() throws InterruptedException, IOException {
        screenRecorder.start();
        setup();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://app-web.preprd.pluto.tv/");
        driver.manage().window().maximize();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Iniciar Sesión")));
//        driver.findElement(
//                        By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']"))
//                .click();
        driver.findElement(By.xpath("(//a[text()='Iniciar Sesión'])")).click();
        driver.findElement(By.xpath("//input[@name='emailAddress']")).sendKeys("123123abc@yahoo.com");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//input[@type='password']")));
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("aaaaaa");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        long launchInTime = System.currentTimeMillis();
//        wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//button[contains(@aria-label,'Account, signed in')]")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;
        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        long launchOutTime = System.currentTimeMillis();
        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + "milliseconds");
        test.pass("App launched successfully.");
        test.info("App launch time: " + duration + " milliseconds");
        screenRecorder.stop();
        driver.quit();
    }

    @AfterClass
    public void stopRecording() throws Exception {
        if (screenRecorder != null) {
            screenRecorder.stop();
            System.out.println("Recording stopped. File saved to: " + screenRecorder.getCreatedMovieFiles());
        }
    }

    @AfterClass
    public void tearDown() throws Exception {
        if (driver != null) {
            driver.quit();
        }
    }
}