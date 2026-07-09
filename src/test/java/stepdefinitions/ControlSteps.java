package stepdefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

import actions.methods.Control;
import base.Utils;
import driver.AppDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.Controllocators;

public class ControlSteps {

    private static final Logger logger = LogManager.getLogger(ControlSteps.class);
 Controllocators controlLocators = new Controllocators();
    private Control control;

    @Given("the user opens the Control screen")
    public void the_user_opens_the_control_screen() {
        control = new Control();
        logger.info("Control screen opened successfully");
    }

    @When("the user swipes left")
    public void the_user_swipes_left() {
        
       Utils.swipeElement(controlLocators.swString(), "left", 0.75);

    }

    


    @Then("the Control title should be {string}")
    public void the_control_title_should_be(String expectedText) {
        control.getControlText(expectedText);
    }

    @Then("the Ready status should be {string}")
    public void the_ready_status_should_be(String expectedText) {
        control.getReadyText(expectedText);
    }

    @When("the user swipes up")
    public void the_user_swipes_up()  {
       WebElement swipeArea = AppDriver.getDriver().findElement(controlLocators.swString());

System.out.println("Swipe area displayed: " + swipeArea.isDisplayed());
       
        Utils.swipeElement(controlLocators.swString1(), "up", 0.75);
    }

    @Then("the Performance text should be {string}")
    public void the_performance_text_should_be(String expectedText) {
        control.getPerformanceText(expectedText);
    }

    // @Then("the Hill Hold text should be {string}")
    // public void the_hill_hold_text_should_be(String expectedText) {
    //     control.getHillholdText(expectedText);
    // }

    @Then("the user toggles Hill Hold")
    public void the_user_toggles_hill_hold() {
        control.toggleHillHold();
    }

    @Then("the user toggles ABS or Rear ABS")
    public void the_user_toggles_abs_or_rear_abs() throws InterruptedException {
        Thread.sleep(4000);
        control.toggleABSOrRearABS();
    }

    @Then("the user toggles Traction Control")
    public void the_user_toggles_traction_control() throws InterruptedException {
        Thread.sleep(3000);
        control.toggleTractionControl();
    }

@Then("the user adjusts Regen")
public void the_user_adjusts_regen() throws InterruptedException {

    WebElement regenElement = Utils.waitForElementVisible(controlLocators.regen());

    Utils.dragElement(regenElement, "up", 1);

    Thread.sleep(5000);

    Utils.dragElement(regenElement, "down", 1);
}


    @Then("the user clicks Violette")
public void the_user_clicks_violette() {

    control.clickViolette();
    control.getVioletteText("Violette");
}

    @Then("the user opens Crash Alert")
public void the_user_opens_crash_alert() {

    control.getCrashAlertText("CRASH ALERT");
    control.openCrashAlertFlow();
}

    @Then("the user handles ACWS")
    public void the_user_handles_acws() throws InterruptedException {
        Thread.sleep(3000);
        //control.getDeltawaitcg("DELTA WATCH");
       // control.getActivityText("ACTIVITIES");
       // Thread.sleep(4000);
        control.handleACWS();
    }
@Then("the user resets Trips")
public void the_user_resets_trips() throws InterruptedException {

    control.handleTripsReset();

    control.trip1();

    Thread.sleep(2000);

    control.tripsClick();

    control.trip2();

    control.tripsClick();

    control.trip3();

    control.tripsClick();
}

    @Then("the user opens Console")
    public void theUserSelectsTheRadarOrParallaxTheme() {
        control.selectRadarOrParallaxTheme();
    }


   

    @Then("the user selects Day Auto or Night mode")
    public void the_user_selects_day_auto_or_night_mode()  {

      

        control.selectDayAutoOrNightMode();
    }

  @Then("the user verifies Bluetooth")
public void the_user_verifies_bluetooth() {

   

    control.bluetooth();

}

    @Then("all Control interactions should complete successfully")
    public void all_control_interactions_should_complete_successfully() {
        logger.info("Control scenario completed successfully");
    }
}

    


