package AndroidTV;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidStartScreenRecordingOptions;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.qameta.allure.Attachment;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class AndriodTVMexico {

    public AppiumDriverLocalService appiumServiceBuilder;
    UiAutomator2Options options=new UiAutomator2Options();
    public AndroidDriver driver;
    public WebDriverWait wait;
    public long startTime;
    public long endTime;
    private Workbook workbook;
    private Sheet sheet;
    private int rowIndex = 0;
    private File resultFile = new File("test_results.xlsx");
    private final ByteArrayOutputStream consoleOutputStream = new ByteArrayOutputStream();
    private final PrintStream originalSystemOut = System.out;

    @BeforeClass
    public void applaunch () throws MalformedURLException, URISyntaxException {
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


        appiumServiceBuilder = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\10828404\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress("127.0.0.1").usingPort(4723).build();
        appiumServiceBuilder.start();
        options.setDeviceName("Amazon AFTHA001");
//		options.setApp("C:\\Users\\Test\\eclipse-workspace\\PracticeField\\src\\test\\java\\resources\\gha-app-leanback-amazonRelease-RC-5.52.1-362b73596c.apk");
        options.setAppPackage("tv.pluto.android");
        options.setAppActivity("tv.pluto.android.EntryPoint");
        options.setAdbExecTimeout(Duration.ofMinutes(5));
        options.skipServerInstallation();
        options.setCapability("newCommandTimeout", 600);



    }

    public void writeToExcel(String testName, long duration, String status) {
        Row row = sheet.createRow(rowIndex++);
        row.createCell(0).setCellValue(testName);
        row.createCell(1).setCellValue(duration);
        row.createCell(2).setCellValue(status);

        // Save to file
        writeWorkbookToFile();
    }

    private void writeWorkbookToFile() {
        try (FileOutputStream fileOut = new FileOutputStream(resultFile)) {
            workbook.write(fileOut);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @Attachment(value = "Captured Console Output", type = "text/plain")
    public String attachConsoleOutput(String output) {
        return output;
    }
    @Attachment(value = "ScreenRecording", type = "video/mp4")
    public byte[] attachScreenRecording(File videoFile) throws IOException {
        return Files.readAllBytes(videoFile.toPath());
    }

    @Test
    public void ExecutionMethod() throws MalformedURLException, URISyntaxException, InterruptedException {
        AndroidTvApplicationLaunch();
        categoryChangeInLiveTv();
        moviePlayInLiveTv();
        onDemandCategoryChange();
        onDemandMovieChange();
        search();
        signIn();

    }
    @Step("Android Tv App launch")
    @Severity(SeverityLevel.CRITICAL)
    public void AndroidTvApplicationLaunch() throws MalformedURLException, URISyntaxException {
        driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        wait=new WebDriverWait(driver,Duration.ofSeconds(30));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        long startTimeOnceAppClicked=System.currentTimeMillis();
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"tv.pluto.android:id/top_container\"]")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"tv.pluto.android:id/top_container\"]")));
        long endTimeOnceNotnowPageLoaded=System.currentTimeMillis();
        String base64String1=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat1 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now1 = LocalDateTime.now();
        String fileName1="Recorded_video"+dateTimeFormat1.format(now1)+".mp4";
        byte[] data1=java.util.Base64.getDecoder().decode(base64String1);
        try (FileOutputStream stream = new FileOutputStream("C:\\Users\\10828404\\Videos\\"+fileName1)) {
            stream.write(data1);
        } catch (IOException e) {
            e.printStackTrace();
        }
        long durationForAppLaunch=endTimeOnceNotnowPageLoaded-startTimeOnceAppClicked;
        System.out.println("TimeTaken for app launch "+durationForAppLaunch+" milliseconds");



        writeToExcel("Android Tv App launch", durationForAppLaunch, "Passed");
        attachConsoleOutput(consoleOutputStream.toString());

    }
    @Step("category Change In LiveTv")
    @Severity(SeverityLevel.CRITICAL)
    public void categoryChangeInLiveTv() throws InterruptedException {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));

        // Wait for initial element to be present
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.ImageView[@resource-id='tv.pluto.android:id/rocker_channel_logo']")));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));

        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.view.View[@resource-id='tv.pluto.android:id/view_expanded_row_channel_logo_space_holder']")));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));

        try {
            WebElement dismissButton = driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id='tv.pluto.android:id/snackbar_dismiss_button']"));
            if (dismissButton.isDisplayed()) {
                driver.pressKey(new KeyEvent(AndroidKey.DPAD_RIGHT));
                driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
                dismissButton.click();
                System.out.println("Pop-up dismissed.");
            }
        } catch (NoSuchElementException e) {
            System.out.println("No pop-up found.");
        }

        driver.pressKey(new KeyEvent(AndroidKey.DPAD_LEFT));
        long startedTimeBeforeClickingAnotherCategory = System.currentTimeMillis();
        Thread.sleep(1000);
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));

        long endTimeAfterCategoryChange = System.currentTimeMillis();

        // Fix: Use presenceOfElementLocated instead of visibilityOfAllElementsLocatedBy
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.ImageView[@resource-id='tv.pluto.android:id/collapsed_row_channel_logo']")));
        } catch (TimeoutException e) {
            System.out.println("Category change element not found within timeout.");
        }

        // Stop recording and save video
        String base64String = driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now = LocalDateTime.now();
        String fileName = "Recorded_video" + dateTimeFormat.format(now) + ".mp4";

        byte[] data = java.util.Base64.getDecoder().decode(base64String);
        try (FileOutputStream stream = new FileOutputStream("C:\\Users\\10828404\\Videos\\" + fileName)) {
            stream.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }

        long durationForCategoryChange = endTimeAfterCategoryChange - startedTimeBeforeClickingAnotherCategory;
        System.out.println("Time taken for live category change: " + durationForCategoryChange + " milliseconds");

        writeToExcel("category Change In LiveTv", durationForCategoryChange, "Passed");
        attachConsoleOutput(consoleOutputStream.toString());
    }

    @Step("Movie Play In Live Tv")
    @Severity(SeverityLevel.CRITICAL)
    public void moviePlayInLiveTv() {

        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));

        driver.pressKey(new KeyEvent(AndroidKey.DPAD_RIGHT));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        //driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));

        // Wait for element presence instead of visibility
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath("//android.widget.ImageView[@resource-id='tv.pluto.android:id/collapsed_row_channel_logo']")));
        } catch (TimeoutException e) {
            System.out.println("Movie category logo not found within timeout.");
        }
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        long startTimeAfterClickingNewMovie = System.currentTimeMillis();


        // Wait for movie to start by checking for an expected UI change
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.ProgressBar"))); // Example: Wait for loading indicator to disappear
        } catch (TimeoutException e) {
            System.out.println("Loading screen did not disappear in time.");
        }


        long timeTakenForMoviePlay = System.currentTimeMillis();
        long durationForMoviePlay = timeTakenForMoviePlay - startTimeAfterClickingNewMovie;

        System.out.println("Time taken for live movie playing is: " + durationForMoviePlay + " milliseconds");

        // Stop screen recording and save video
        String base64String = driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now = LocalDateTime.now();
        String fileName = "Recorded_video" + dateTimeFormat.format(now) + ".mp4";

        byte[] data = java.util.Base64.getDecoder().decode(base64String);
        try (FileOutputStream stream = new FileOutputStream("C:\\Users\\10828404\\Videos\\" + fileName)) {
            stream.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }

        writeToExcel("Duration For Movie Play", durationForMoviePlay, "Passed");
        attachConsoleOutput(consoleOutputStream.toString());
    }

    @Step("OnDemand Category Change")
    @Severity(SeverityLevel.CRITICAL)
    public void onDemandCategoryChange() {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_LEFT));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_LEFT));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Button[@resource-id=\"tv.pluto.android:id/button\" and @text=\"On Demand\"]")));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        long startedTimeBeforeClickingAnotherCatogoryInOnDemand=System.currentTimeMillis();

        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(8)));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"tv.pluto.android:id/category_vertical_grid_view\"]/android.view.ViewGroup/android.view.ViewGroup")));

        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));


        long endTimeAfterCategoryChangeInOndemand=System.currentTimeMillis();
        String base64String5=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat5 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now5 = LocalDateTime.now();
        String fileName5="Recorded_video"+dateTimeFormat5.format(now5)+".mp4";
        byte[] data5=java.util.Base64.getDecoder().decode(base64String5);
        try (FileOutputStream stream = new FileOutputStream("C:\\Users\\10828404\\Videos\\"+fileName5)) {
            stream.write(data5);
        } catch (IOException e) {
            e.printStackTrace();
        }
        long durationForCategoryChangeInOnDemand=endTimeAfterCategoryChangeInOndemand-startedTimeBeforeClickingAnotherCatogoryInOnDemand;
        System.out.println("TimeTaken for catagory change in OnDemand tv is "+durationForCategoryChangeInOnDemand+" milliseconds");

        writeToExcel("OnDemand Category Change", durationForCategoryChangeInOnDemand, "Passed");
        attachConsoleOutput(consoleOutputStream.toString());

    }
    @Step("on Demand Movie Change")
    @Severity(SeverityLevel.CRITICAL)
    public void onDemandMovieChange() throws InterruptedException {
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(9)));

        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));

        long startTimeAfterClickingNewMovieOnDemand = System.currentTimeMillis();

        // wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//android.view.View[@resource-id=\"tv.pluto.android:id/row_background\"])")));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_RIGHT));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("(//android.widget.ImageView[@content-desc=\"Muestra la imagen del logotipo del elemento de la serie\"])[1]")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Reproducir, Temporada 1, Episodio 1\"]"))).click();
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(8)));
        // wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"tv.pluto.android.debug:id/exo_subtitles\"]/android.view.View")));

// Wait for element presence instead of visibility
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"tv.pluto.android:id/exo_subtitles\"]/android.view.View")));
        } catch (TimeoutException e) {
            System.out.println("Movie category logo not found within timeout.");
        }
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));


        long timeTakenForMoviePlayOnDemand = System.currentTimeMillis();


        long durationForMoviePlayForOnDemandMovie = timeTakenForMoviePlayOnDemand - startTimeAfterClickingNewMovieOnDemand;
        System.out.println("Time taken for VOD movie playing is: " + durationForMoviePlayForOnDemandMovie + " milliseconds");

        String base64String6 = driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat6 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now6 = LocalDateTime.now();
        String fileName6 = "Recorded_video" + dateTimeFormat6.format(now6) + ".mp4";

        byte[] data6 = java.util.Base64.getDecoder().decode(base64String6);
        try (FileOutputStream stream = new FileOutputStream("C:\\Users\\10828404\\Videos\\" + fileName6)) {
            stream.write(data6);
        } catch (IOException e) {
            e.printStackTrace();
        }

        writeToExcel("on Demand Movie Change", durationForMoviePlayForOnDemandMovie, "Passed");
        attachConsoleOutput(consoleOutputStream.toString());
    }

    @Step("search")
    @Severity(SeverityLevel.CRITICAL)
    public void search() throws InterruptedException {
        Thread.sleep(5000);
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Botón de Pausa. Presione derecha para controles de video, presione izquierda para accesar el menu principal")));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_LEFT));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"tv.pluto.android:id/section_list\"]")));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));

        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"tv.pluto.android:id/search_field\"]")));
        long searchingTime=System.currentTimeMillis();
        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"tv.pluto.android:id/search_field\"]")).sendKeys("Smiley");
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_LEFT));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
       // wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.GridView[@resource-id=\"tv.pluto.android:id/search_recycler\"]")));
        Thread.sleep(6000);

        //using Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.GridView[@resource-id='tv.pluto.android:id/search_recycler']")));
        element.click();


        driver.findElement(AppiumBy.xpath("//android.widget.GridView[@resource-id=\"tv.pluto.android:id/search_recycler\"]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//android.widget.ImageView[@resource-id=\"tv.pluto.android:id/image\"])")));
        //   Thread.sleep(1000);
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//android.widget.Button[@resource-id=\"tv.pluto.android:id/badge\"])")));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//android.widget.TextView[@resource-id=\"tv.pluto.android:id/rating\"])")));
        long searchingCompletedTime=System.currentTimeMillis();
        //  driver.pressKey(new KeyEvent(AndroidKey.BACK));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"tv.pluto.android:id/section_list\"]")));
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        long durationForSearch=searchingCompletedTime-searchingTime;
        System.out.println("Time taken for search is : "+durationForSearch+"milliseconds");
        String base64String7=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat7 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now7 = LocalDateTime.now();
        String fileName7="Recorded_video"+dateTimeFormat7.format(now7)+".mp4";
        byte[] data7=java.util.Base64.getDecoder().decode(base64String7);
        try (FileOutputStream stream = new FileOutputStream("C:\\Users\\10828404\\Videos\\"+fileName7)) {
            stream.write(data7);
        } catch (IOException e) {
            e.printStackTrace();
        }
        writeToExcel("search", durationForSearch, "Passed");
        attachConsoleOutput(consoleOutputStream.toString());

    }
    @Step("signIn")
    @Severity(SeverityLevel.CRITICAL)

    public void signIn() throws InterruptedException {

        Thread.sleep(3000);
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));

        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//android.widget.RelativeLayout[@resource-id=\"tv.pluto.android:id/section_item_container\"])/android.view.ViewGroup")));
        //android.view.ViewGroup[@resource-id="tv.pluto.android:id/root_view"]

        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));

        driver.pressKey(new KeyEvent(AndroidKey.DPAD_RIGHT));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));


        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("tv.pluto.android:id/feature_leanback_profile_v2_email_edit_text")));
        //  driver.pressKey(new KeyEvent(AndroidKey.BACK));
        //   wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"tv.pluto.android:id/lib_field_edit_text\"]")));
        driver.findElement(AppiumBy.xpath("tv.pluto.android:id/feature_leanback_profile_v2_email_edit_text")).sendKeys("int1@p.tv");
        Thread.sleep(5000);
       // driver.pressKey(new KeyEvent(AndroidKey.BACK));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofMinutes(5)));
        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"PasswordField\"]")).sendKeys("aaaaaa");
       // driver.pressKey(new KeyEvent(AndroidKey.BACK));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
        driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        long startTimeAfterClickingSignin=System.currentTimeMillis();
      //  driver.pressKey(new KeyEvent(AndroidKey.DPAD_DOWN));
      //  driver.pressKey(new KeyEvent(AndroidKey.DPAD_CENTER));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("tv.pluto.android:id/frameLayoutRoot")));
        long TimeTakenForElementsPresent=System.currentTimeMillis();
        long durationForSignin=TimeTakenForElementsPresent-startTimeAfterClickingSignin;
        System.out.println("Time taken for signed in is : "+durationForSignin+"milliseconds");
        String base64String4=driver.stopRecordingScreen();
        DateTimeFormatter dateTimeFormat4 = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        LocalDateTime now4 = LocalDateTime.now();
        String fileName4="Recorded_video"+dateTimeFormat4.format(now4)+".mp4";
        byte[] data4=java.util.Base64.getDecoder().decode(base64String4);
        try (FileOutputStream stream = new FileOutputStream("C:\\Users\\10828404\\Videos\\"+fileName4)) {
            stream.write(data4);
        } catch (IOException e) {
            e.printStackTrace();
        }
        writeToExcel("signIn", durationForSignin, "Passed");
        attachConsoleOutput(consoleOutputStream.toString());
    }



    @AfterClass
    public void serverOff() {
        appiumServiceBuilder.stop();
    }
}

