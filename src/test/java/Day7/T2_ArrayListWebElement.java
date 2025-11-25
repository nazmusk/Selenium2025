package Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class T2_ArrayListWebElement {
    public static void main(String[] args) {
        //setup chrome driver with options maximise and icognito
        ChromeOptions options=new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        //setup driver with chrome options
        WebDriver driver=new ChromeDriver(options);
        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");
        //store all links from the top into an array list of web elements
        ArrayList<WebElement>links=new ArrayList<> (driver.findElements(By.xpath("//*[@role='menuitem']")));
        //click on 4th link
        links.get(3).click();
        //quit the driver
        driver.quit();
    }
}
