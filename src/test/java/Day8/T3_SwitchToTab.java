package Day8;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T3_SwitchToTab {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        //navigate to mortgage calculator site
        driver.navigate().to("https://www.fideliscare.org");
        Thread.sleep(2000);
       driver.findElements(By.xpath("//*[text()='Shop for a Plan']")).get(0).click();
       //click on second shop for a plan link
        Thread.sleep(2000);
       driver.findElements(By.xpath("//*[text()='Shop for a Plan']")).get(0).click();
        //call the scroll function
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebElement element= driver.findElement(By.xpath("//*[contains(text(),'Search for a medical professional')]"));
        jse.executeScript("arguments[0].scrollIntoView(true);",element);
        Thread.sleep(2000);
        driver.findElements(By.xpath("//*[contains(text(),'Search')]")).get(5).click();
        //switch to the new tab
        ArrayList<String>tabs=new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        driver.findElement(By.xpath("//*[@id='searchLocation']")).sendKeys("10001");
        Thread.sleep(2000);
        driver.quit();
    }
}
