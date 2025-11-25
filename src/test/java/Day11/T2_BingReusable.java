package Day11;

import ReusableMethods.StaticMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_BingReusable {
    public static void main(String[] args) {
        //set up your webidriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

//navigate to bing home
        driver.navigate().to("https://www.bing.com");

//enter a keyword on bing search field
        StaticMethods.sendKeysMethod(driver,"//*[@name='q']","Cars","Search Field");
//click on search icon
        StaticMethods.clickMethod(driver,"//*[@id='search_icon']","Search Icon");
    }
}
