package Day14;

import ReusableMethods.AnnotationMethods;
import ReusableMethods.ReusableMethodsLoggers;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

public class T2_ReusableAnnotations  extends AnnotationMethods {
    @Test
    public void calculateMonthlyPayment(){
        //navigate to mlcalc home
        driver.navigate().to("https://www.mlcalc.com");
        //enter purchase price
        ReusableMethodsLoggers.sendKeysMethod(driver,"//*[@id='ma']","450000","Purchase Price Field",logger);
        //enter down payment
        ReusableMethodsLoggers.sendKeysMethod(driver,"//*[@id='dp']","90000","Down Payment Field",logger);
        //click on calculate
        ReusableMethodsLoggers.clickMethod(driver,"//*[@value='Calculate']","Calculate Button",logger);
        //capture monthly payment
        String monthlyPayment = ReusableMethodsLoggers.getTextMethod(driver,"//*[@class='bigtext']","Monthly Payment Text",logger);
        System.out.println("Monthly Payment is: " + monthlyPayment);
        logger.log(LogStatus.INFO,"Monthly Payment is: " + monthlyPayment);

    }//end of test
}
