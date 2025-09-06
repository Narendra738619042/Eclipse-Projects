package Andriod_Mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidStartScreenRecordingOptions;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.monte.screenrecorder.ScreenRecorder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class AndroidMobileGER {
    public AppiumDriverLocalService appiumServiceBuilder;
    UiAutomator2Options options=new UiAutomator2Options();
    public AndroidDriver driver;
    public WebElement tvNotificationAlert;
    public WebDriverWait wait;
    private final ByteArrayOutputStream consoleOutputStream = new ByteArrayOutputStream();
    private final PrintStream originalSystemOut = System.out;
    private Workbook workbook;
    private Sheet sheet;
    private int rowIndex = 0;
    //private File resultFile = new File("C:\\Users\\Test\\eclipse-workspace\\PracticeField\\src\\test\\java\\web\\test_results.xlsx");
    public ScreenRecorder screenRecorder;


    @BeforeClass
    public void AppLaunch() throws MalformedURLException, URISyntaxException {

        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("Test Results");
        Row headerRow = sheet.createRow(rowIndex++);
        headerRow.createCell(0).setCellValue("Test Name");
        headerRow.createCell(1).setCellValue("Duration (ms)");
        headerRow.createCell(2).setCellValue("Status");
        headerRow.createCell(3).setCellValue("Video Link");

//	        if (resultFile.exists()) {
//	            resultFile.delete();
//	    }
        appiumServiceBuilder = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\10714054\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress("127.0.0.1").usingPort(4723).build();
        appiumServiceBuilder.start();
        options.setDeviceName("motorola moto g62 5G");
        //options.setApp("C:\\Users\\Test\\eclipse-workspace\\PracticeField\\src\\test\\java\\resources\\gha-app-leanback-googleRelease-GM-5.51.0-aa44b89a07.apks");
        options.setAppPackage("tv.pluto.android");
        options.setAppActivity("tv.pluto.android.EntryPoint");
        //options.noReset();

    }

    public void writeToExcel(String testName, long duration, String status) {
        Row row = sheet.createRow(rowIndex++);
        row.createCell(0).setCellValue(testName);
        row.createCell(1).setCellValue(duration);
        row.createCell(2).setCellValue(status);
    }

    @Test
    public void LiveTvCategoryChange() throws MalformedURLException, URISyntaxException, InterruptedException {

        //Applaunch

        driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        long startTimeOnceAppClicked=System.currentTimeMillis();
    //    handlingOneTrust();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")));
        //driver.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[2]/android.view.View[2]")).click();
        handlingPermission();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/lib_player_ui_shutter_featured_artwork\"]")));
        long endTimeOnceNotnowPageLoaded=System.currentTimeMillis();
        String base64String1=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat1 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now1 = LocalDateTime.now();
        String fileName1="Recorded_video"+dateTimeFormat1.format(now1)+".mp4";
        byte[] data1=java.util.Base64.getDecoder().decode(base64String1);
        try (java.io.FileOutputStream stream = new java.io.FileOutputStream("C:\\Users\\10714054\\Videos\\"+fileName1)) {
            stream.write(data1);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        long durationForAppLaunch=endTimeOnceNotnowPageLoaded-startTimeOnceAppClicked;
        //File videoFile = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("TimeTaken for app launch ", durationForAppLaunch, "Passed");
        System.out.println("TimeTaken for app launch "+durationForAppLaunch+" milliseconds");

        //CatagoryChangeInLiveTv

        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        long startedTimeBeforeClickingAnotherCatogory=System.currentTimeMillis();
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(AppiumBy.xpath("//android.widget.Button[@content-desc=\"ValenCrimes\"]")));
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc=\"ValenCrimes\"]")).click();
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(AppiumBy.xpath("(//android.view.View[@resource-id=\"tv.pluto.android:id/feature_mobileguide_v2_episode_background_shape\"])[1]")));
        long endTimeAfterCategoryChange=System.currentTimeMillis();
        String base64String2=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat2 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now2 = LocalDateTime.now();
        String fileName2="Recorded_video"+dateTimeFormat2.format(now2)+".mp4";
        byte[] data2=java.util.Base64.getDecoder().decode(base64String2);
        try (java.io.FileOutputStream stream = new java.io.FileOutputStream("C:\\Users\\10714054\\Videos\\"+fileName2)) {
            stream.write(data2);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        long durationForCategoryChange=endTimeAfterCategoryChange-startedTimeBeforeClickingAnotherCatogory;
        //File videoFile1 = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("TimeTaken for app launch ", durationForAppLaunch, "Passed");
        System.out.println("TimeTaken for catagory change in live tv is "+durationForCategoryChange+" milliseconds");

        //LiveToMoviePlayBack

        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        driver.findElement(AppiumBy.xpath("(//android.view.View[@resource-id=\"tv.pluto.android:id/feature_mobileguide_v2_episode_background_shape\"])[1]")).click();
        long startTimeAfterClickingNewMovie=System.currentTimeMillis();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/lib_player_ui_shutter_featured_artwork\"]")));
        long TimeTakenForMoviePlay=System.currentTimeMillis();
        long durationForMoviePlay=TimeTakenForMoviePlay-startTimeAfterClickingNewMovie;
        //File videoFile2 = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("TimeTaken for app launch ", durationForAppLaunch, "Passed");
        System.out.println("Time taken for movie playing is : "+durationForMoviePlay+"milliseconds");
        String base64String3=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat3 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now3 = LocalDateTime.now();
        String fileName3="Recorded_video"+dateTimeFormat3.format(now3)+".mp4";
        byte[] data3=java.util.Base64.getDecoder().decode(base64String3);
        try (java.io.FileOutputStream stream = new java.io.FileOutputStream("C:\\Users\\10714054\\Videos\\"+fileName3)) {
            stream.write(data3);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

        //OnDemandCategoryChange

        driver.findElement(AppiumBy.accessibilityId("On Demand")).click();
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        long startedTimeBeforeClickingAnotherCatogoryInOnDemand=System.currentTimeMillis();
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Neu auf Pluto TV\"]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        long endTimeAfterCategoryChangeInOndemand=System.currentTimeMillis();
        String base64String5=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat5 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now5 = LocalDateTime.now();
        String fileName5="Recorded_video"+dateTimeFormat5.format(now5)+".mp4";
        byte[] data5=java.util.Base64.getDecoder().decode(base64String5);
        try (java.io.FileOutputStream stream = new java.io.FileOutputStream("C:\\Users\\10714054\\Videos\\"+fileName5)) {
            stream.write(data5);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        long durationForCategoryChangeInOnDemand=endTimeAfterCategoryChangeInOndemand-startedTimeBeforeClickingAnotherCatogoryInOnDemand;
        //File videoFile3 = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("TimeTaken for app launch ", durationForAppLaunch, "Passed");
        System.out.println("TimeTaken for catagory change in OnDemand tv is "+durationForCategoryChangeInOnDemand+" milliseconds");

        //OnDemandMovieChannelChange

        PointerInput finger=new PointerInput(Kind.TOUCH,"finger");
        Sequence swipe=new Sequence(finger,1).addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 130, 339)) // Start point
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 172, 958)) // End point
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipe));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/feature_mobile_hero_carousel_art_image_view\"])[1]")));
        driver.findElement(AppiumBy.xpath("(//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/feature_mobile_hero_carousel_art_image_view\"])[2]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Button[@resource-id=\"tv.pluto.android:id/feature_mobile_ondemand_button_watch_mobile\"]")));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"tv.pluto.android:id/feature_mobile_ondemand_button_watch_mobile\"]")).click();
        long startTimeAfterClickingNewMovieOnDemand=System.currentTimeMillis();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//android.view.View[@resource-id=\"tv.pluto.android:id/lib_player_ui_controls_background_dimming_background\"]")));
//		wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/lib_player_ui_shutter_featured_artwork\"]")));
        long TimeTakenForMoviePlayOnDemand=System.currentTimeMillis();
        driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"tv.pluto.android:id/lib_avia_surfaceview\"]")).click();
        long durationForMoviePlayForOnDemandMovie=TimeTakenForMoviePlayOnDemand-startTimeAfterClickingNewMovieOnDemand;
        //File videoFile4 = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("TimeTaken for app launch ", durationForAppLaunch, "Passed");
        System.out.println("Time taken for movie playing is : "+durationForMoviePlayForOnDemandMovie+"milliseconds");
        String base64String6=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat6 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now6 = LocalDateTime.now();
        String fileName6="Recorded_video"+dateTimeFormat6.format(now6)+".mp4";
        byte[] data6=java.util.Base64.getDecoder().decode(base64String6);
        try (java.io.FileOutputStream stream = new java.io.FileOutputStream("C:\\Users\\10714054\\Videos\\"+fileName6)) {
            stream.write(data6);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

        //Search

        driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"tv.pluto.android:id/lib_avia_surfaceview\"]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Back")));
        driver.findElement(AppiumBy.accessibilityId("Back")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Go Back")));
        driver.findElement(AppiumBy.accessibilityId("Go Back")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Search")));
        driver.findElement(AppiumBy.accessibilityId("Search")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"tv.pluto.android:id/edit_text_search_input\"]")));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        long searchingTime=System.currentTimeMillis();
        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"tv.pluto.android:id/edit_text_search_input\"]")).sendKeys("Almost Famous");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("(//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/placeholder_poster\"])")));
        long searchingCompletedTime=System.currentTimeMillis();
        long durationForSearch=searchingCompletedTime-searchingTime;
        //File videoFile5 = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("TimeTaken for app launch ", durationForAppLaunch, "Passed");
        System.out.println("Time taken for search is : "+durationForSearch+"milliseconds");
        String base64String7=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat7 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now7 = LocalDateTime.now();
        String fileName7="Recorded_video"+dateTimeFormat7.format(now7)+".mp4";
        byte[] data7=java.util.Base64.getDecoder().decode(base64String7);
        try (java.io.FileOutputStream stream = new java.io.FileOutputStream("C:\\Users\\10714054\\Videos\\"+fileName7)) {
            stream.write(data7);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

        //SignIn

        driver.findElement(AppiumBy.accessibilityId("Back")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/navigation_bar_item_icon_view\"])[1]")));
        driver.findElement(AppiumBy.xpath("(//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/navigation_bar_item_icon_view\"])[1]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Sign In, Button")));
        driver.findElement(AppiumBy.accessibilityId("Sign In, Button")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"tv.pluto.android:id/library_uikit_mobile_emailEditText\"]")));
        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"tv.pluto.android:id/library_uikit_mobile_emailEditText\"]")).sendKeys("int@p.tv");

        driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"PillButton\"]/android.widget.Button")).click();
        //contentSaving();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.view.View[@resource-id=\"SignInTextButtonForgotPassword\"]/android.widget.Button")));
        driver.findElement(AppiumBy.id("tv.pluto.android:id/library_uikit_mobile_emailEditText")).sendKeys("aaaaaa");
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"PillButton\"]/android.widget.Button")).click();
        long startTimeAfterClickingSignin=System.currentTimeMillis();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"tv.pluto.android:id/snackbar_text\"]")));
        long TimeTakenForElementsPresent=System.currentTimeMillis();
        long durationForSignin=TimeTakenForElementsPresent-startTimeAfterClickingSignin;
        //File videoFile6 = screenRecorder.getCreatedMovieFiles().get(0);
        writeToExcel("TimeTaken for app launch ", durationForAppLaunch, "Passed");
        System.out.println("Time taken for signed in is : "+durationForSignin+"milliseconds");
        String base64String4=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat4 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now4 = LocalDateTime.now();
        String fileName4="Recorded_video"+dateTimeFormat4.format(now4)+".mp4";
        byte[] data4=java.util.Base64.getDecoder().decode(base64String4);
        try (java.io.FileOutputStream stream = new java.io.FileOutputStream("C:\\Users\\10714054\\Videos\\"+fileName4)) {
            stream.write(data4);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

        driver.quit();
    }

    public void handlingPermission() throws MalformedURLException, URISyntaxException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")));
        if(driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")).isDisplayed()) {
            driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")).click();
        }else {
            System.out.println("Permission notification not appeared");
        }
    }
//	public void handlingOneTrust() {
//		wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Button[@resource-id=\"tv.pluto.android:id/btn_accept_cookies\"]")));
//		if(driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"tv.pluto.android:id/btn_accept_cookies\"]")).isDisplayed()) {
//			driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"tv.pluto.android:id/btn_accept_cookies\"]")).click();
//		}else {
//			System.out.println("One trust is not visible");
//		}
//	}

//	public void contentSaving() {
//		wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"PrimaryButtonText\"]")));
//		if(driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"PrimaryButtonText\"]")).isDisplayed()) {
//		driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"PrimaryButtonText\"]")).click();
//	}else {
//		System.out.println("Content not visible");
//	}
//	}

    @AfterClass
    public void serverOff1() {
        appiumServiceBuilder.stop();
    }

}
