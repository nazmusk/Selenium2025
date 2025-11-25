package Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_Contains {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        //navigate to bing site
        driver.navigate().to("https://www.bing.com");
        Thread.sleep(2000);
        driver.findElements(By.xpath("//*[contains(@class,'scope')]")).get(2).click();
        driver.quit();
    }
}
