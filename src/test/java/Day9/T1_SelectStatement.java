package Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T1_SelectStatement {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        //navigate to mortgage calculator site
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2000);
        WebElement strMonth= driver.findElement(By.xpath("//*[contains(@name,'start_month')]"));
        Select dropdown=new Select(strMonth);
        //select by visible text
        dropdown.selectByVisibleText("Jun");
        Thread.sleep(2000);
        //select by value
       // dropdown.selectByValue("12");
        Thread.sleep(2000);
        //select by index
        //dropdown.selectByIndex(6);
        Thread.sleep(2000);
        driver.quit();
    }
}
