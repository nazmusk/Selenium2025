package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_FindElements {
    public static void main(String[] args) throws InterruptedException {
        //intialize chrome options
        ChromeOptions options=new ChromeOptions();
        //add maximize argument
        options.addArguments("start-maximized");
        //add incognito argument
        options.addArguments("incognito");
        //define new chrome driver with options
        WebDriver driver=new ChromeDriver(options);
        //navigate to uhc home page
        driver.navigate().to("https://www.uhc.com");
        driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();
        Thread.sleep(2000);
        driver.findElements(By.xpath("//[text()='Health insurance Plans']")).get(2).click();
    }
}
