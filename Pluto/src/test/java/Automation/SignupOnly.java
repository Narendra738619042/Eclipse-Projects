package Automation;

import org.monte.media.FormatKeys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.monte.media.Format;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import javax.security.auth.login.AppConfigurationEntry;
import javax.security.auth.login.Configuration;
import java.awt.*;
import java.awt.GraphicsConfiguration;
import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

public class SignupOnly extends Reprting {
	private ScreenRecorder screenRecorder;

	@Test
	public void SignUpOnly() throws Exception {
		SignupOnly example = new SignupOnly();
		example.startRecording();
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.notifications", 2); // Disable notifications
		prefs.put("profile.default_content_setting_values.popups", 2); // Disable popups
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		example.startRecording();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://app-web.preprd.pluto.tv/");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Sign In")));
		driver.findElement(
				By.xpath("//button[@class='button-0-2-163 toastButton-0-2-171 account variant-rounded color-primary']"))
				.click();
		driver.findElement(By.linkText("Sign In")).click();
		driver.findElement(By.id("emailAddress")).sendKeys("199v@p.tv");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@placeholder='Please enter a password']")));
		driver.findElement(By.id("password")).sendKeys("KLSP@family01");
		driver.findElement(By.id("name")).sendKeys("Sankar K K");
		driver.findElement(By.xpath("//button[contains(@class,'genderControlButton')]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@data-id='Male']")));
		driver.findElement(By.xpath("//li[@data-id='Male']")).click();
		WebElement dateOfBirth = driver.findElement(By.id("dateOfBirth"));
		dateOfBirth.click();
		dateOfBirth.sendKeys("04/01/2001");
		driver.findElement(By.xpath("//button[text()='Sign Up']")).click();
		long launchInTime = System.currentTimeMillis();
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//button[contains(@aria-label,'Account, signed in')]")));
		long launchOutTime = System.currentTimeMillis();
		long duration = launchOutTime - launchInTime;
		System.out.println("Duration: " + duration + "milliseconds");
		test.pass("App launched successfully.");
		test.info("App launch time: " + duration + " milliseconds");
		example.stopRecording();
		driver.quit();
	}

	@BeforeClass
	public void startRecording() throws Exception {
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

	@AfterClass
	public void stopRecording() throws Exception {
		if (screenRecorder != null) {
			screenRecorder.stop();
			System.out.println("Recording stopped. File saved to: " + screenRecorder.getCreatedMovieFiles());
		}
	}
}