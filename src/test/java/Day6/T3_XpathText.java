package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T3_XpathText {
    public static void main(String[] args) throws InterruptedException {
        //intialize chrome options
        ChromeOptions options=new ChromeOptions();
        //add maximize argument
        options.addArguments("start-maximized");
        //add incognito argument
        options.addArguments("incognito");
        //define new chrome driver with options
        WebDriver driver=new ChromeDriver(options);
        //navigate to united healthcare home page
        driver.navigate().to("https://www.uhc.com");
        Thread.sleep(2000);
        //click on shop insurance using xpath text()
        driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();
        //click on health insrance plan using xpath text()
        //driver.findElement(By.xpath("//*[text()='Health Insurance Plans']")).click();
        //quit the driver
        driver.quit();
    }
}
