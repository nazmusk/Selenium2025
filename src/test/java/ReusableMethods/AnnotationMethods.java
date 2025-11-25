package ReusableMethods;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class AnnotationMethods {

    public static WebDriver driver;
    public static ExtentReports reports;
    public static ExtentTest logger;

    @BeforeSuite
    public void setupSuite() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        reports = new ExtentReports("src/main/java/HTML_Report/AutomationReport.html", true);
    }

    @AfterSuite
    public void postActions() {
        driver.quit();
        reports.endTest(logger);
        reports.flush();
    }

    @BeforeMethod
    public void captureTestName(Method methodName) {
        logger = reports.startTest(methodName.getName());
    }
}
