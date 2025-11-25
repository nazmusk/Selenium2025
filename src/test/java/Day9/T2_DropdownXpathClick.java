package Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_DropdownXpathClick {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        //navigate to mortgage calculator site
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
        driver.findElement(By.xpath("//*[text()='May']")).click();
        driver.quit();
    }
}
