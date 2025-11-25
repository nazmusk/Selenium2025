package Day8;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_ScrollIntoView {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        //navigate to mortgage calculator site
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2000);
        //call the scroll function
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebElement viewLoan= driver.findElement(By.xpath("//*[@id='toggle_pie']"));
        jse.executeScript("arguments[0].scrollIntoView(true);",viewLoan);
        Thread.sleep(2000);
        driver.quit();
    }
}
