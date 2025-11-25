package Day13;

import ReusableMethods.StaticMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class T1_DependsOnMethod {
    WebDriver driver;
    @BeforeSuite
    public void setupDriver(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }
    @AfterSuite
    public void quitDriver() {
        driver.quit();
    }
    @Test
    public void BingSearchTest(){
        driver.navigate().to("https://www.bing.com");
        StaticMethods.sendKeysMethod(driver,"//*[@name='q']","Cars","Search Field");
        StaticMethods.clickMethod(driver,"//*[@id='search_icon']","Search Icon");
    }

    @Test(dependsOnMethods = "BingSearchTest")
    public void SearchResult(){
        StaticMethods.clickMethod(driver,"//*[@id='b-scopeListItem-copilotsearch']","Search Tab");
        //capture ai text
        String result=StaticMethods.getTextMethod(driver,"//*[@class='b_cs_disclaimer']","AI Text");
        System.out.println("Search result text is: "+result);
    }
}

