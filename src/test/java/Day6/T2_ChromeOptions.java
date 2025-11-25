package Day6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T2_ChromeOptions {
    public static void main(String[] args) {
        //intialize chrome options
        ChromeOptions options=new ChromeOptions();
        //add maximize argument
        options.addArguments("start-maximized");
        //add incognito argument
        options.addArguments("incognito");
        //define new chrome driver with options
        WebDriver driver=new ChromeDriver(options);
        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");
        //quit the driver
        driver.quit();
    }
}
