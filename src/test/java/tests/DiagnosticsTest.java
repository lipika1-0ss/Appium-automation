
	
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
import pages.Diagnostics;


public class DiagnosticsTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(DiagnosticsTest.class);

    @Test(priority = 1, description = "Verify diagnostics functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Navigate to diagnostics and verify interactions")
    @Story("Diagnostics feature validation")
    public void verifyDiagnosticsFlow()    {
        // ✅ Create instance of the page object
        Diagnostics diagnostics = new Diagnostics();
        
 // ✅ Swipe left twice on diagnostics screen
        for (int i = 0; i < 2; i++) {
            Utils.swipeElement(diagnostics.swipeArea, "left", 0.75);
            logger.info("Swiped left on diagnostics screen.");
        }

        // ✅ Scroll up and interact with diagnostics details
        Utils.swipeElement(diagnostics.swipeArea, "up", 0.75);
        logger.info("Swiped up on diagnostics screen.");

        diagnostics.openTyrePressure();
        logger.info("Verified tyre pressure view.");

        diagnostics.openBatteryHealth();
        logger.info("Verified battery health view.");

        diagnostics.openScheduleService();
        logger.info("Verified schedule service view.");
        
    }
}

