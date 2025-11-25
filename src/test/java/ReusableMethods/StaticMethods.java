package ReusableMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StaticMethods {
    public static void clickMethod(WebDriver driver,String xpath, String elementName){
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
        } catch (Exception e) {
            System.out.println("Unable to click on "+elementName+ " "+e);
        }
    }

    public static void clickbyIndex(WebDriver driver,String xpath, int index, String elementName){
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
        } catch (Exception e) {
            System.out.println("Unable to click on "+elementName+ " "+e);
        }
    }

    public static void sendKeysMethod(WebDriver driver,String xpath, String userValue, String elementName){
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        } catch (Exception e) {
            System.out.println("Unable to send keys on "+elementName+ " "+e);
        }
    }

    // method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text method
}
