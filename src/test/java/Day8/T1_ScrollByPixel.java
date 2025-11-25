package Day8;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ScrollByPixel {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        //navigate to mortgage calculator site
        driver.navigate().to("https://www.mortgagecalculator.org");
        //scroll down by 500 pixels using javascript executor
        JavascriptExecutor jse=(JavascriptExecutor) driver;
        jse.executeScript("scroll(0,500)");
        //quit the driver
        driver.quit();
    }
}
