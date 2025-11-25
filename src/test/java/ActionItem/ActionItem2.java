package ActionItem;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ActionItem2 {
    public static void main(String[] args) throws InterruptedException {
        //declare chrome options variable
        ChromeOptions options = new ChromeOptions();

        //maximize for windows
        options.addArguments("start-maximized");
        options.addArguments("incognito");

        //define the webdriver
        WebDriver driver = new ChromeDriver(options);
        driver.navigate().to("https://search.brave.com");

        //define search bar
        WebElement search = driver.findElement(By.xpath("//*[@id='searchbox']"));
        search.click();
        //send keyword
        search.sendKeys("car");
        Thread.sleep(2000);
        //click search
        driver.findElement(By.xpath("//*[@id='submit-button']")).click();
        //define results and print
        String result = driver.findElement(By.xpath("//*[@class='info-banners-content svelte-1lmo35u']")).getText();
        System.out.println("The search result is: " + result);
        driver.quit();
    }
}