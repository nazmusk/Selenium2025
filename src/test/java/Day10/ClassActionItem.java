package Day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class ClassActionItem {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        ArrayList<String>zipCodes=new ArrayList<>();
        zipCodes.add("11003");
        zipCodes.add("91324");

        ArrayList<String>policyStart=new ArrayList<>();
        policyStart.add("11-04-2025");
        policyStart.add("11-15-2025");

        ArrayList<String>homeAddress=new ArrayList<>();
        homeAddress.add("115 Benson Ave");
        homeAddress.add("2465 Sunset Blvd");

        ArrayList<String>firstName=new ArrayList<>();
        firstName.add("John");
        firstName.add("Jane");

        ArrayList<String>lastName=new ArrayList<>();
        lastName.add("Doe");
        lastName.add("Smith");

        ArrayList<String>coFirstName=new ArrayList<>();
        coFirstName.add("Mary");
        coFirstName.add("Anna");

        ArrayList<String>coLastName=new ArrayList<>();
        coLastName.add("Doe");
        coLastName.add("Smith");

//navigate to statefarm home page
        driver.navigate().to("https://www.statefarm.com");
        Thread.sleep(2500);
        driver.findElement(By.xpath("//*[@aria-label='Get a Quote']")).click();
        Thread.sleep(2000);
        WebElement type=driver.findElement(By.xpath("//*[@id='product-select1']"));
        type.click();
        Select dropdown=new Select(type);
        dropdown.selectByValue("Homeowners");
    }
}
