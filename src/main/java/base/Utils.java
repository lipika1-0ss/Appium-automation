package base;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.google.common.collect.ImmutableMap;

import driver.AppDriver;

public class Utils {

    public static void waitForElementVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void swipeElement(WebElement element, String direction, double percent) {
        ((JavascriptExecutor) AppDriver.getDriver()).executeScript("mobile: swipeGesture",
            ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(),
                            "direction", direction,
                            "percent", percent));
    }

    public static void scrollElement(WebElement element, String direction, double percent) {
        ((JavascriptExecutor) AppDriver.getDriver()).executeScript("mobile: scrollGesture",
            ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(),
                            "direction", direction,
                            "percent", percent));
    }
    
    public static void dragElement(WebElement element, String direction, double percent) {
        // Scroll up
        ((JavascriptExecutor) AppDriver.getDriver()).executeScript("mobile: scrollGesture",
            ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", direction,
                "percent", percent
            ));

       
      
    }

   
    
        
        
        public static void safeClick(WebElement element) {
            try {
                waitForElementVisible(element);
                element.click();
            } catch (Exception e) {
                // Fallback: JS click if normal click fails
                ((JavascriptExecutor) AppDriver.getDriver()).executeScript(
                    "mobile: clickGesture",
                    ImmutableMap.of("elementId", ((RemoteWebElement) element).getId())
                );
            }
    }

    

	public void VerifyText(String actualText, String ExpectedText, String Error)
    {
        actualText = actualText.replaceAll("[//n//r]+", " ")
        .replaceAll("\\s+", " ").trim();

        System.out.println("Actual Text :" + actualText);
        System.out.println("Actual Text :" + ExpectedText);
        Assert.assertEquals(actualText, ExpectedText, Error);


    }

    
    
}


