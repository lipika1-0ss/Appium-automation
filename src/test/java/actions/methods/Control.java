package actions.methods;





import org.openqa.selenium.WebElement;

import base.Utils;
import driver.AppDriver;
import pageobjects.Controllocators;

public class Control extends BasePage{
    Controllocators controlLocators = new Controllocators();
	//public AndroidDriver driver;

	

	
	// @AndroidFindBy(xpath = Controllocators.SW_STRING)
    // public WebElement swipeArea;
       
	//
	
	
	// @AndroidFindBy(uiAutomator = Controllocators.SW_STRING1)
    // public WebElement swipeupElement;
	
	
	


   
// @AndroidFindBy(xpath="//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[5]")
// public WebElement swipedown;


	 

public String getControlText(String expectedMessage) {
   return getTextAndVerify(
    Utils.waitForElementVisible(controlLocators.controls()),
    expectedMessage,
    "CONTROL text is incorrect");
}

public String getReadyText(String expectedMessage) {
    return getTextAndVerify(
            Utils.waitForElementVisible(controlLocators.ready()),
            expectedMessage,
            "READY text is incorrect");
}


public String getPerformanceText(String expectedMessage) {
    return getTextAndVerify(
            Utils.waitForElementVisible(controlLocators.performance()),
            expectedMessage,
            "Performance text is incorrect");
}





// public String getHillholdText(String expectedMessage ){
// return getTextAndVerify( hillhold ,expectedMessage, "HILL HOLD text is incorrect");

// }
public String getRearAbsText(String expectedMessage) {
    return getTextAndVerify(
            Utils.waitForElementVisible(controlLocators.rearAbs()),
            expectedMessage,
            "Rear ABS text is incorrect");
}


public String getVioletteText(String expectedMessage) {
    return getTextAndVerify(
            Utils.waitForElementVisible(controlLocators.violette()),
            expectedMessage,
            "Violette text is incorrect");
}


public String getCrashAlertText(String expectedMessage) {
    return getTextAndVerify(
            Utils.waitForElementVisible(controlLocators.crashAlert()),
            expectedMessage,
            "Crash Alert text is incorrect");
}




// public String getActivityText(String expectedMessage ){
// return getTextAndVerify(Activities,expectedMessage, "Activity  text is incorrect");

// }
// public String getDeltawaitcg(String expectedMessage ){
// return getTextAndVerify(deltawatchindication,expectedMessage, "deltawatchindication  text is incorrect");

//}




	
	public void toggleHillHold() {

    WebElement hillHold = Utils.waitForElementVisible(controlLocators.hillhold());

    if ("false".equals(hillHold.getAttribute("checked"))) {
        hillHold.click();
        System.out.println("Hill Hold enabled.");
    } else {
        System.out.println("Hill Hold already ON.");
    }
}
	
	public void toggleABSOrRearABS() {

    try {

        if (Utils.waitForElementVisible(controlLocators.rearAbs()).isDisplayed()) {
            Utils.safeClick(controlLocators.rearAbs());
            System.out.println("Rear ABS toggled.");
        }

    } catch (Exception e) {

        try {

            if (Utils.waitForElementVisible(controlLocators.abs()).isDisplayed()) {
                Utils.safeClick(controlLocators.abs());
                System.out.println("ABS toggled.");
            }

        } catch (Exception ex) {
            System.out.println("Neither ABS nor Rear ABS found.");
        }
    }
}
      
        
        
        
        public void toggleTractionControl() throws InterruptedException {

    for (int i = 0; i < 3; i++) {
        Utils.safeClick(controlLocators.tractionControl());
        //Thread.sleep(2000);
    }

    System.out.println("Traction Control toggled.");
}
        
        public void clickViolette() {

    Utils.safeClick(controlLocators.violette());

    System.out.println("Clicked on Violette");
}

       public void openCrashAlertFlow() {

    Utils.safeClick(controlLocators.crashAlert());

    Utils.safeClick(controlLocators.imageView());

    AppDriver.getDriver().navigate().back();
}


public void handleACWS() {

    Utils.safeClick(controlLocators.acws());

    AppDriver.getDriver().navigate().back();

    Utils.safeClick(controlLocators.deltaWatch());

    AppDriver.getDriver().navigate().back();
}
        
       public void handleTripsReset() {
    Utils.safeClick(controlLocators.trips());
}

public void trip1() {
    Utils.safeClick(controlLocators.reset());
}

public void tripsClick() {
    Utils.safeClick(controlLocators.resetButton1());
}

public void trip2() {
    Utils.safeClick(controlLocators.resetButton());
}

public void trip3() {
    Utils.safeClick(controlLocators.resetButton2());
}

                // Read state from content-desc (can change to "text"/"checked" if needed)
               
        public void selectRadarOrParallaxTheme() {

    Utils.safeClick(controlLocators.console());

    try {

        Utils.waitForElementVisible(controlLocators.radar());

        Utils.safeClick(controlLocators.radar());

    } catch (Exception e) {

        Utils.safeClick(controlLocators.parallaxTheme());
    }
}
        
        
        
        
        
       public void selectDayAutoOrNightMode() {

    try {

        Utils.safeClick(controlLocators.dayMode());

    } catch (Exception e) {

        try {

            Utils.safeClick(controlLocators.autoMode());

        } catch (Exception ex) {

            Utils.safeClick(controlLocators.nightTheme());
        }
    }
}
    



    
 

public void bluetooth() {

    Utils.safeClick(controlLocators.bluetoothDisconnected());

    AppDriver.getDriver().navigate().back();
}
         
}

    
        
