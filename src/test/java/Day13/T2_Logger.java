package Day13;

import ReusableMethods.ReusableMethodsLoggers;
import ReusableMethods.StaticMethods;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.ILoggerFactory;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class T2_Logger {
    WebDriver driver;
    ExtentReports reports;
    ExtentTest logger;

    @BeforeSuite
    public void setupDriver(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        reports=new ExtentReports("src//main//java//HTML_Report//ExtentReport.html",true);
    }
    @AfterSuite
    public void quitDriver() {
        driver.quit();
        reports.endTest(logger);
    }
    @Test
    public void BingSearchTest(){
        driver.navigate().to("https://www.bing.com");
        ReusableMethodsLoggers.sendKeysMethod(driver,"//*[@name='q']","Cars","Search Field",logger);
        ReusableMethodsLoggers.clickMethod(driver,"//*[@id='search_icon']","Search Icon",logger);
    }

    @Test(dependsOnMethods = "BingSearchTest")
    public void SearchResult(){
        StaticMethods.clickMethod(driver,"//*[@id='b-scopeListItem-copilotsearch']","Search Tab");
        //capture ai text
        String result=StaticMethods.getTextMethod(driver,"//*[@class='b_cs_disclaimer']","AI Text");
        System.out.println("Search result text is: "+result);
    }
}

