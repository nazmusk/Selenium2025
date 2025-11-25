package Day5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T1_DataDriven {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Baseball");
        sports.add("Tennis");
        sports.add("Cricket");
        sports.add("Football");

        WebDriver driver=new ChromeDriver();
        for (int i=0;i<sports.size();i++){
            driver.navigate().to("https://www.bing.com");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            driver.manage().window().maximize();
            driver.findElement(org.openqa.selenium.By.xpath("//*[@name='q']")).sendKeys(sports.get(i));
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            driver.findElement(org.openqa.selenium.By.xpath("//*[@id='search_icon']")).click();
        }
        driver.quit();
    }
}
