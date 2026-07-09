package actions.methods;

import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import driver.AppDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Diagnostics extends BasePage {

    private static final org.apache.logging.log4j.Logger log = LogManager.getLogger(Diagnostics.class);
   

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View")
    public WebElement swipeArea;

    @AndroidFindBy(xpath= "//android.view.View[@content-desc=\"Tyre Pressure\n"
    		+ "Ideal\n"
    		+ "Front: 32 PSI\n"
    		+ "Rear: 32 PSI\"]")
    private WebElement tyrePressure;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Battery Health\n"
    		+ "Excellent\n"
    		+ "Battery: 81 %\n"
    		+ "Limit: 90 %\"]")
    private WebElement batteryHealth;

    @AndroidFindBy(accessibility = "View")
    private WebElement viewButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Schedule Service\"]\n"
    		+ "")
    private WebElement scheduleservice;
 
   
    

    public void openTyrePressure() {
        wait.until(ExpectedConditions.elementToBeClickable(tyrePressure)).click();
        AppDriver.getDriver().navigate().back();
    }

    public void openBatteryHealth() {
        wait.until(ExpectedConditions.elementToBeClickable(batteryHealth)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewButton)).click();
        AppDriver.getDriver().navigate().back();
        AppDriver.getDriver().navigate().back();
    }

    public void openScheduleService() {
        wait.until(ExpectedConditions.elementToBeClickable(scheduleservice)).click();
    }
}



