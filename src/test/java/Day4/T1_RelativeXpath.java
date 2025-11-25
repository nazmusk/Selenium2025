package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_RelativeXpath {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.bing.com");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("sports");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();
    }
}
