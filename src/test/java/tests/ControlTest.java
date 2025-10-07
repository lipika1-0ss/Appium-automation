package tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import base.BaseTest;
import base.Utils;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.Control;

public class ControlTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(ControlTest.class);





    @Test(priority = 1, description = "Verify Hill Hold functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Navigate to control and verify Hill Hold toggle")
    @Story("Control Feature Validation")
    public void swipeLeft() throws InterruptedException {
        
        Control control = new Control();
        Utils.swipeElement(control.swipeArea, "left", 0.75);
        
    }
     @Test(priority = 2, description = "Verify Control text in control screen")
     @Severity(SeverityLevel.CRITICAL)
@Description("Navigate to control and verify Control text")
@Story("Control Feature Validation")
public void verifycontrolText() throws InterruptedException {
    Control control = new Control();
    control.getControlText("CONTROLS");

  control.getReadyText("READY");
     //log.debug(text);
    
}


@Test(priority = 3, description = "Verify Hill Hold functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Navigate to control and verify Hill Hold toggle")
    @Story("Control Feature Validation")
    public void swipeUP() throws InterruptedException {
        Control control = new Control();
        
        Utils.swipeElement(control.swipeArea, "up", 0.75);
        control.toggleHillHold();
    }
    @Test(priority = 4, description = "Verify ABS functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Toggle ABS if available")
    @Story("Control Feature Validation")
    public void testABS() throws InterruptedException {
        Control control = new Control();
        Thread.sleep(3000);
        control.toggleABSOrRearABS();
    }

    @Test(priority = 5, description = "Verify Traction Control cycling")
    @Severity(SeverityLevel.NORMAL)
    @Description("Cycle through traction control levels and validate")
    @Story("Control Feature Validation")
    public void testTractionControl() throws InterruptedException {
        Control control = new Control();
        Thread.sleep(3000);
        control.toggleTractionControl();
    }

    @Test(priority = 6, description = "Verify Regen adjustment")
    @Severity(SeverityLevel.NORMAL)
    @Description("Adjust regen up and down regardless of starting value")
    @Story("Control Feature Validation")
    public void testRegenAdjustment() throws InterruptedException {
        Control control = new Control();

        Utils.dragElement(control.Regen, "up", 1);   // use int not double
        Thread.sleep(5000);
        Utils.dragElement(control.Regen, "down", 1);
        System.out.println(">>> smoke test executed <<<");
    }
    
    
    @Test(priority = 7, description = "Verify Violette click functionality")
    @Severity(SeverityLevel.NORMAL)
    @Description("Click on Violette option and validate navigation")
    @Story("Control Feature Validation")
    public void testClickViolette() throws InterruptedException {
        Control control = new Control();
        Thread.sleep(3000);
        control.getclickviolette();
        System.out.println("Violette option clicked successfully!");
    }
 @Test(priority = 8, description = "Verify Crash Alert flow functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Navigate to Crash Alert, update contact, and return back")
    @Story("Control Feature Validation")
    public void testCrashAlertFlow() throws InterruptedException {
        Control control = new Control();

        // wait a bit to ensure page is loaded (replace with explicit wait if needed)
        Thread.sleep(2000);

        // Call the page method
        control.openCrashAlertFlow();

        System.out.println("✅ Crash Alert flow executed successfully!");
    }

@Test(priority = 9, description = "Verify ACWS click functionality")
@Severity(SeverityLevel.NORMAL)
@Description("Click on ACWS option and validate navigation")
@Story("Control Feature Validation")
public void testHandleACWS() throws InterruptedException {
    Control control = new Control();
    Thread.sleep(3000);
    control.handleACWS();
    
    System.out.println("ACWS option clicked successfully!");
}

@Test(priority = 10, description = "Verify Trips Reset functionality")
    @Severity(SeverityLevel.NORMAL)
    @Description("Click on Trips tab and reset traction controls 3 times")
    @Story("Control Feature Validation")
    public void testHandleTripsReset() throws InterruptedException {
        Control control = new Control();

control.handleTripsReset();
Thread.sleep(3000);
control.tripsclick();


}




}






