package ActionItem;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ActionItem3 {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options=new ChromeOptions();
        //add maximize argument
        options.addArguments("start-maximized");
        //add incognito argument
        options.addArguments("incognito");
        //define new chrome driver with options
        WebDriver driver=new ChromeDriver(options);
        //navigate to webMD home page
        driver.navigate().to("https://www.webmd.com");
        String title=driver.getTitle();
        //verify the actual title matches the expected title
        if (title.equals("WebMD - Better information. Better health.")){
            System.out.println("Title matches. Test Passed");
        }else {
            System.out.println("Title doesn't match. Test Failed");
        }
        //click on find a doctor
        driver.findElement(By.xpath("//*[text()='Find a Doctor']")).click();
        Thread.sleep(2000);
        //click on Find Providers by Specialty
        driver.findElement(By.xpath("//*[text()='Find Providers by Specialty']")).click();
        Thread.sleep(4000);
        //click on view all from find by specialty
        driver.findElement(By.xpath("//*[text()='View All']")).click();


        driver.quit();


    }
}
