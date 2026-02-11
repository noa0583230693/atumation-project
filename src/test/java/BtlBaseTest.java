import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import extentions.ExtentReportExtension;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.EdgeDriverManager;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import report.ExtentTestManager;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;





@ExtendWith(ExtentReportExtension.class)
public class BtlBaseTest {

    WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;
    protected static ExtentSparkReporter reporter;
    @BeforeAll
    public static void startTests(){
        System.out.println("התחלת טסטים");
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        reporter = new ExtentSparkReporter("./target/test-output/ExtentReport_"+timestamp+".html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @AfterAll
    public static void endTests(){
        System.out.println("סיום טסטים");
       extent.flush();
    }


    @BeforeEach
    public void loadDriver(){
       test = extent.createTest("Example", "דוגמה לשימוש ב Extent Report");
       test.info("start load driver");
        String webType = System.getProperty("webType","chrome");
        if(webType.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }else {
            WebDriverManager.edgedriver().setup();
//            driver = new EdgeDriver();
        }
        driver.manage().window().maximize();
        driver.get("https://www.btl.gov.il/Pages/default.aspx");
    }

    @AfterEach
    public void closeDriverAndScreenShot(TestInfo testInfo){


        ExtentTest test = ExtentTestManager.getTest();

        // אם הטסט נכשל – Extent כבר יודע
        if (test.getModel().getStatus().toString().equalsIgnoreCase("FAIL")) {

            String screenshotPath = takeScreenshot(
                    testInfo.getDisplayName()
            );

            if (screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath);
            }
        }
        driver.quit();
    }


    protected String takeScreenshot(String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String path = "test-output/screenshots/"
                    + testName + "_" + System.currentTimeMillis() + ".png";

            File dest = new File(path);
            dest.getParentFile().mkdirs();

            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

            return path;
        } catch (Exception e) {
            return null;
        }
    }
}


