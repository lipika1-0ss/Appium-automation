package stepdefinitions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import actions.methods.LogIn;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LogInSteps {
    private static final Logger logger = LogManager.getLogger(AssistSteps.class);
 private LogIn login = new LogIn();  


    @Given("the user clicks on Get Started")
    public void the_user_clicks_on_get_started() {
        login = new LogIn();
        login.clickGetStarted();
    }

    @When("the user clicks on the phone number field")
    public void the_user_clicks_on_the_phone_number_field() {
        login.clickPhonenumberField();
    }

    @When("the user enters the phone number")
    public void the_user_enters_the_phone_number() {
        login.sendPhonenumber();
    }

    @When("the user clicks Continue")
    public void the_user_clicks_continue() {
        login.clickContinue();
    }

    @When("the user clicks the OTP field")
    public void the_user_clicks_the_otp_field() {
        login.clickotpField();
    }

    @When("the user enters the OTP")
    public void the_user_enters_the_otp() {
        login.sendotp();
    }

    @Then("the user clicks OTP Continue")
    public void the_user_clicks_otp_continue() {
        login.clickOtpContinue();
    }
}
    





