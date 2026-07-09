package stepdefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import actions.methods.Assist;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AssistSteps {
    //Map Gherkin steps to Java methods.

    private static final Logger logger = LogManager.getLogger(AssistSteps.class);

    private Assist assist;

    @Given("the user opens the Assist screen")
    public void the_user_opens_the_assist_screen() {
        assist = new Assist();   // Create object after driver init
        assist.clickAssist();
    }

    @When("the user clicks Feedback")
    public void the_user_clicks_feedback() {
        assist.clickFeedback();
    }

    @And("the user enters feedback description")
    public void the_user_enters_feedback_description() {
        assist.enterDescription();   // ✅ FIXED
    }

    @And("the user submits the report issue")
    public void the_user_submits_the_report_issue() {
        assist.clickReportIssue();    // ✅ FIXED
    }


    @And("the user opens the user manual")
    public void the_user_opens_the_user_manual() {
        assist.openUserManual();      // ✅ FIXED
    }
    @When("the user opens privacy")
    public void the_user_opens_privacy() {
        assist.clickPrivacy();         // ✅ FIXED
    }
    @And("the user opens terms")
    public void the_user_opens_terms() {
        assist.clickTerms();           // ✅ FIXED
    }

    @And("the user opens privacy notice")
    public void the_user_opens_privacy_notice() {
        assist.clickPrivacyNotice();   // ✅ FIXED
    }

    @And("the user opens lockdown")
    public void the_user_opens_lockdown() {
        assist.openLockdown();        // ✅ FIXED
    }

    @And("the user opens roadside assist")
    public void the_user_opens_roadside_assist() {
        assist.openRoadsideAssist();  // ✅ FIXED
    }

    @And("the user opens uv squadron")
    public void the_user_opens_uv_squadron() {
        assist.openUvSquadron();      // ✅ FIXED
    }

    @And("the user opens contact us")
    public void the_user_opens_contact_us() {
        assist.openContactUs();       // ✅ FIXED
    }

    @Then("all Assist interactions should complete successfully")
    public void all_assist_interactions_should_complete_successfully() {
        logger.info("Assist scenario completed successfully");
    }
}