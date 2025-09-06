package Perfomance;

import io.qameta.allure.Attachment;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.monte.media.Format;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.awt.Rectangle;
import java.awt.*;
import java.io.*;
import java.nio.file.Files;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.monte.media.VideoFormatKeys.*;

//@Listeners(io.qameta.allure.testng.AllureTestNg.class)
public class PerfomanceGermany2025 {

    private WebDriver driver;
    private WebDriverWait wait;
    private ScreenRecorder screenRecorder;
    private final ByteArrayOutputStream consoleOutputStream = new ByteArrayOutputStream();
    private final PrintStream originalSystemOut = System.out;
    public PerfomanceGermany2025() {
        super();
    }
    private Workbook workbook;
    private Sheet sheet;
    private int rowIndex = 0;
    private File resultFile = new File("test_results.xlsx");
    @BeforeClass
    public void setup() throws Exception {
        // Initialize WebDriver
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        System.setOut(new PrintStream(consoleOutputStream));
        // Initialize and start screen recording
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

        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("Test Results");
        Row headerRow = sheet.createRow(rowIndex++);
        headerRow.createCell(0).setCellValue("Test Name");
        headerRow.createCell(1).setCellValue("Duration (ms)");
        headerRow.createCell(2).setCellValue("Status");
        headerRow.createCell(3).setCellValue("Video Link");

        if (resultFile.exists()) {
            resultFile.delete();
        }
    }

    public void writeToExcel(String testName, long duration, String status, String videoLink) {
        Row row = sheet.createRow(rowIndex++);
        row.createCell(0).setCellValue(testName);
        row.createCell(1).setCellValue(duration);
        row.createCell(2).setCellValue(status);
        row.createCell(3).setCellValue(videoLink);
    }


    @Attachment(value = "Captured Console Output", type = "text/plain")
    public String attachConsoleOutput(String output) {
        return output;
    }
    @Attachment(value = "ScreenRecording", type = "video/mp4")
    public byte[] attachScreenRecording(File videoFile) throws IOException {
        return Files.readAllBytes(videoFile.toPath());
    }

    @Step("Test cases execution")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void PerfomanceTesting () throws InterruptedException, IOException {
        // Test 1: App Launch Time
        appLaunchTest();


        // Test 2: Live Category Switch
        liveCategorySwitchTest();

        // Test 3: Live Channel Change
        LiveChannelChange();

        // Test 4: VOD Category Switch
        vodCategorySwitchTest();

        // Test 5: VOD Playback
        VODPlayback();

        // Test 6: Search
       searchTest();

        // Test 7: Sign-in
       signInTest();

    }
    //@Test
    @Step("App Launch Test")
    @Severity(SeverityLevel.CRITICAL)
    public void appLaunchTest() throws InterruptedException, IOException {
        screenRecorder.start();
        System.out.println("Recording started...");
        driver.get("https://pluto.tv/gsa/");
        long startTime = System.currentTimeMillis();
        driver.manage().window().maximize();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='name-item']")));
        long endTime = System.currentTimeMillis();
        long duration = System.currentTimeMillis() - startTime;
        Thread.sleep(2000);
        screenRecorder.stop();
        System.out.println("App launch time: " + duration + " milliseconds");
//        test.pass("App launched successfully.");
//        test.info("App launch time: " + duration + " milliseconds");
        File videoFile = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("App Launch", duration, "Passed", videoFile.getAbsolutePath());
        attachConsoleOutput(consoleOutputStream.toString());
    }

    // @Test
    @Step("Live Category Switch Test")
    @Severity(SeverityLevel.NORMAL)
    public void liveCategorySwitchTest() throws InterruptedException, IOException {
        screenRecorder.start();
        WebElement element1 = driver.findElement(By.xpath("//span[text()='Sitcoms']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element1);

        Actions actions = new Actions(driver); // Initialize actions here
        WebElement LiveSports = driver.findElement(By.xpath("//span[text()='Live Sports']"));
        actions.moveToElement(LiveSports).click().build().perform();

        long liveCategorySwitchInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;

        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='name-item']")));
        long liveCategorySwitchOutTime = System.currentTimeMillis();
        long duration = liveCategorySwitchOutTime - liveCategorySwitchInTime;
        Thread.sleep(2000);
        screenRecorder.stop();
        System.out.println("Live Category Switch Duration: " + duration + " milliseconds");
//        test.pass("Live Category Switch launched successfully.");
//        test.info("Live Category Switch: " + duration + " milliseconds");
        File videoFile = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("Live Category Switch", duration, "Passed", videoFile.getAbsolutePath());
        attachConsoleOutput(consoleOutputStream.toString());
    }
    //@Test
    @Step("Live Channel Change")
    @Severity(SeverityLevel.NORMAL)
    public void LiveChannelChange() throws InterruptedException, IOException {
        screenRecorder.start();
        WebElement moviesElement = driver.findElement(By.xpath("//span[text()='South Park']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", moviesElement);

        Actions actions = new Actions(driver); // Initialize actions here
        actions.moveToElement(moviesElement);
        actions.sendKeys(Keys.ARROW_UP).click().sendKeys("//div[@aria-label=\"Comedy Central South Park\"]").build().perform();

        long liveChannelChangeInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;

        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='name-item']")));
        long liveChannelChangeOutTime = System.currentTimeMillis();
        Thread.sleep(2000);
        screenRecorder.stop();
        long duration = liveChannelChangeOutTime - liveChannelChangeInTime;
        System.out.println("Live Channel Change Duration: " + duration + " milliseconds");
//        test.pass("Live Channel Change launched successfully.");
//        test.info("Live Channel Change: " + duration + " milliseconds");

        actions.sendKeys(Keys.ESCAPE).perform(); // Exit full-screen
        System.out.println("Full-screen exited using ESC key.");
        attachConsoleOutput(consoleOutputStream.toString());
        File videoFile = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("Live Channel Change", duration, "Passed", videoFile.getAbsolutePath());
    }
    //@Test
    @Step("VOD Category Switch Test")
    @Severity(SeverityLevel.NORMAL)
    public void vodCategorySwitchTest() throws InterruptedException, IOException {
        screenRecorder.start();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@aria-label='On Demand']")));
        driver.findElement(By.xpath("//a[@aria-label='On Demand']")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Sitcoms']")));
        WebElement vodElement = driver.findElement(By.xpath("//span[text()='Sitcoms']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", vodElement);

        Actions actions = new Actions(driver); // Initialize actions here
        actions.moveToElement(driver.findElement(By.xpath("//span[text()='Filme']"))).click().perform();

        long vodCategorySwitchInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;

        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));

        long vodCategorySwitchOutTime = System.currentTimeMillis();
        long duration = vodCategorySwitchOutTime - vodCategorySwitchInTime;
        Thread.sleep(2000);
        screenRecorder.stop();
        System.out.println("VOD Category Switch Duration: " + duration + " milliseconds");
//        test.pass("VOD Category Switch launched successfully.");
//        test.info("VOD Category Switch: " + duration + " milliseconds");
        attachConsoleOutput(consoleOutputStream.toString());
        File videoFile = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("VOD Category Switch", duration, "Passed", videoFile.getAbsolutePath());
    }
//    //@Test
    @Step("VOD Playback Test")
    @Severity(SeverityLevel.NORMAL)
    public void VODPlayback() throws InterruptedException, IOException {
        screenRecorder.start();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.findElement(By.xpath("(//a[@aria-label='Live TV'])[1]")).click();
        driver.findElement(By.xpath("(//a[@aria-label='On Demand'])[1]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Weitere Informationen']")));
        driver.findElement(By.xpath("//span[text()='Weitere Informationen']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Jetzt anschauen']")));
        WebElement watchNow = driver.findElement(By.xpath("//span[text()='Jetzt anschauen']"));

        Actions actions = new Actions(driver); // Initialize actions here
        actions.moveToElement(watchNow).click().build().perform();

        long VODPlaybackInTime = System.currentTimeMillis();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;

        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));

        long VODPlaybackOutTime = System.currentTimeMillis();
        long duration = VODPlaybackOutTime - VODPlaybackInTime;
        Thread.sleep(2000);
        screenRecorder.stop();
        System.out.println("VODPlayback Duration: " + duration + " milliseconds");
//        test.pass("VODPlayback launched successfully.");
//        test.info("VODPlayback: " + duration + " milliseconds");
        File videoFile = screenRecorder.getCreatedMovieFiles().get(0);

        writeToExcel("VOD Playback", duration, "Passed", videoFile.getAbsolutePath());
        actions.sendKeys(Keys.ESCAPE).perform(); // Exit full-screen
        System.out.println("Full-screen exited using ESC key.");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        actions.sendKeys(Keys.ESCAPE).perform(); // Exit full-screen a second time
        System.out.println("Full-screen exited using second ESC key.");

        attachConsoleOutput(consoleOutputStream.toString());
    }

    //@Test
    @Step("Search Test")
    @Severity(SeverityLevel.MINOR)
    public void searchTest() throws InterruptedException, IOException {
        screenRecorder.start();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Suche")));
        driver.findElement(By.xpath("(//a[@href='/search'])[1]")).click();
        driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Almost Famous");
        long launchInTime = System.currentTimeMillis();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        String pageLoadStatus;

        do {
            pageLoadStatus = js.executeScript("return document.readyState").toString();
        } while (!pageLoadStatus.equals("complete"));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@type='button']/img")));
        long launchOutTime = System.currentTimeMillis();

        long duration = launchOutTime - launchInTime;
        Thread.sleep(5000);
        screenRecorder.stop();
        System.out.println("Search Duration: " + duration + " milliseconds");
//        test.pass("Search completed successfully.");
//        test.info("Search time: " + duration+ " milliseconds");
        File videoFile = screenRecorder.getCreatedMovieFiles().get(0);

        writeToExcel("Search time", duration, "Passed", videoFile.getAbsolutePath());
        attachConsoleOutput(consoleOutputStream.toString());
    }
    //@Test
    @Step("Sign In Test")
    @Severity(SeverityLevel.NORMAL)
    public void signInTest() throws InterruptedException, IOException {
        screenRecorder.start();
        driver.findElement(By.linkText("Anmelden")).click();
        driver.findElement(By.id("emailAddress")).sendKeys("123123abc@yahoo.com");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"password\"]")));
        driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("aaaaaa");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        long signInInTime = System.currentTimeMillis();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Willkommen zurück!']")));
        long signInOutTime = System.currentTimeMillis();
        long duration = signInOutTime - signInInTime;
        Thread.sleep(2000);
        screenRecorder.stop();
        System.out.println("Sign-in Duration: " + duration + " milliseconds");
//        test.pass("App launched and signed in successfully.");
//        test.info("Sign-in time: " + duration + " milliseconds");
        File videoFile = screenRecorder.getCreatedMovieFiles().get(0);

        writeToExcel("Sign-in time", duration, "Passed", videoFile.getAbsolutePath());
        attachConsoleOutput(consoleOutputStream.toString());
    }


    @AfterClass
    public void tearDown() throws Exception {
        if (screenRecorder != null) {
            screenRecorder.stop();
            System.out.println("Recording stopped. File saved to: " + screenRecorder.getCreatedMovieFiles());

            // Get the video file that was created by the screen recorder
            File movieFile = screenRecorder.getCreatedMovieFiles().get(0);

            // Attach the video file to the Allure report
            attachScreenRecording(movieFile);

            // Attach the final captured console output to Allure report after all tests
            attachConsoleOutput(consoleOutputStream.toString());
        }

        // Save and close the Excel file properly
        try (FileOutputStream fileOut = new FileOutputStream("test_results.xlsx")) {
            workbook.write(fileOut);
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Close the WebDriver
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully.");
        }

        // Restore the original system output stream
        System.setOut(originalSystemOut);
    }


}
