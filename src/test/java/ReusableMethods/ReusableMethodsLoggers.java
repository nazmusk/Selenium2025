package ReusableMethods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class ReusableMethodsLoggers {
    private static final Logger log = LoggerFactory.getLogger(ReusableMethodsLoggers.class);

    public static void clickMethod(WebDriver driver, String xpath, String elementName, ExtentTest logger){
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            logger.log(LogStatus.PASS,"Successfully clicked on "+elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on "+elementName+ " "+e);
            logger.log(LogStatus.FAIL,"Unable to click on "+elementName+" "+e);
        }
    }

    public static void clickbyIndex(WebDriver driver,String xpath, int index, String elementName, ExtentTest logger){
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
            logger.log(LogStatus.PASS,"Successfully clicked on "+elementName+" at index "+index);
        } catch (Exception e) {
            System.out.println("Unable to click on "+elementName+ " "+e);
            logger.log(LogStatus.FAIL,"Unable to click on "+elementName+" at index "+index+" "+e);
        }
    }

    public static void sendKeysMethod(WebDriver driver,String xpath, String userValue, String elementName, ExtentTest logger){
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);            logger.log(LogStatus.PASS,"Successfully sent keys on "+elementName);
        } catch (Exception e) {
            System.out.println("Unable to send keys on "+elementName+ " "+e);
            logger.log(LogStatus.FAIL,"Unable to send keys on "+elementName+" "+e);
        }
    }

    // method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName,ExtentTest logger) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            logger.log(LogStatus.PASS,"Successfully retrieved text from "+elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            logger.log(LogStatus.FAIL,"Unable to get text on element "+elementName+" "+e);
        }//end of try catch
        return returnValue;
    }//end of get text method
}
