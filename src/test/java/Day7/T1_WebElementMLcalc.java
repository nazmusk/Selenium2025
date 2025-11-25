package Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_WebElementMLcalc {
    public static void main(String[] args) throws InterruptedException {
        //setup chrome options for maximized and incognito
        ChromeOptions options=new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        //setup driver with chrome options
        WebDriver driver=new ChromeDriver(options);
        //navigate to mlcalc homepage
        driver.navigate().to("https://www.mlcalc.com");
        Thread.sleep(2000);
        WebElement pPrice=driver.findElement(By.xpath("//*[@name='ma']"));
        pPrice.clear();
        pPrice.sendKeys("450000");
        //quit the driver
        driver.quit();
    }

}
