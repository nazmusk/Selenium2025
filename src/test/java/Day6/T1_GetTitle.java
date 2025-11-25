package Day6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_GetTitle {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        //navigate to google site
        driver.navigate().to("https://www.google.com");
        //maximize the window
        driver.manage().window().maximize();
        //capture the title of the page
        String title=driver.getTitle();
        //verify the actual title matches the expected title
        if (title.equals("Google")){
            System.out.println("Title matches. Test Passed");
        }else {
            System.out.println("Title doesn't match. Test Failed");
        }
        driver.quit();
    }
}
