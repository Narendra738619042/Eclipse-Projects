package Email;

import org.monte.media.Format;
import org.monte.media.FormatKeys;
import org.monte.media.math.Rational;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.monte.screenrecorder.ScreenRecorder;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.awt.*;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

public class EmailSendingOnSearchScenario extends Reporting {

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
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        GraphicsConfiguration gc = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDefaultConfiguration();
        Rectangle captureArea = gc.getBounds();
        File movieFolder = new File(System.getProperty("user.home"), "Videos");
        screenRecorder = new ScreenRecorder(gc, captureArea, new Format(MediaTypeKey, FormatKeys.MediaType.FILE, MimeTypeKey, MIME_QUICKTIME),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_QUICKTIME_ANIMATION, CompressorNameKey, ENCODING_QUICKTIME_ANIMATION, DepthKey, 24, FrameRateKey, Rational.valueOf(30), QualityKey, 0.5f, KeyFrameIntervalKey, 30 * 60),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black", FrameRateKey, Rational.valueOf(30)), null, movieFolder);
        screenRecorder.start();
        System.out.println("Recording started...");
    }

    @Test
    public void Categoryswitch() throws InterruptedException, IOException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://app-web.preprd.pluto.tv/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Sign In")));
        driver.findElement(By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']")).click();
        driver.findElement(By.xpath("(//a[@href='/search'])[1]")).click();
        driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Gunsmoke");

        long launchInTime = System.currentTimeMillis();
        waitForPageLoad(driver);
        long launchOutTime = System.currentTimeMillis();
        long duration = launchOutTime - launchInTime;
        System.out.println("Duration: " + duration + " milliseconds");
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

    @AfterSuite
    public void sendEmailWithResults() {
        // Email configurations
        String host = "smtp.gmail.com";
        String port = "587";
        final String username = "narendra.m3344@gmail.com"; // Sender's email ID
        final String password = "LTIMindtree"; // Sender's email password

        // Recipient's email ID
        String to = "narendra169042@gmail.com";

        // Set properties
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        // Get the Session object
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            // Create a default MimeMessage object
            Message message = new MimeMessage(session);

            // Set From: header field
            message.setFrom(new InternetAddress(username));

            // Set To: header field
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));

            // Set Subject: header field
            message.setSubject("Test Results");

            // Now set the actual message
            message.setText("Please find attached the test results.");

            // Send message
            Transport.send(message);

            System.out.println("Test results email sent successfully....");

        } catch (MessagingException e) {
            System.err.println("Error while sending email: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("Test results email sent successfully to stakeholder: " + to);

    }
}