package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_GetText {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.bing.com");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("cricket");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();
        //capture the search results and print it
        String results = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
        System.out.println("Result is: " + results);

// print only the search number from the results
        String[] arrayMessage = results.split(" ");
        System.out.println("Search Number is " + arrayMessage[1]);

//quit the session
        driver.quit();
    }
}