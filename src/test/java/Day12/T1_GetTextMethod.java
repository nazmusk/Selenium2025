package Day12;

import ReusableMethods.StaticMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_GetTextMethod {
    public static void main(String[] args) {
        //set up your webidriver
        ChromeOptions options=new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        WebDriver driver = new ChromeDriver(options);


        //navigate to aol home
        driver.navigate().to("https://www.aol.com");
        StaticMethods.sendKeysMethod(driver,"//*[@name'q']","Cars","Search Field");
        StaticMethods.clickMethod(driver,"//*[@name=submitIcon']","Search Icon");
        String result=StaticMethods.getTextMethod(driver,"//*[@class='dd fst lst']","Search Result");
        String[] arrayResult=result.split(" ");
        System.out.println("Search number is: "+arrayResult[1]);
        driver.quit();

    }
}
