package hooks;

import java.io.IOException;
import java.net.URISyntaxException;

import driver.AppDriver;
import driver.AppFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    //Initializes and quits the Appium driver before and after scenarios.
@Before
    public void setup() throws IOException, URISyntaxException {
        System.out.println("Launching app...");
        AppFactory.launchApp();
    }

    @After
    public void tearDown() {
        if (AppDriver.getDriver() != null) {
            AppDriver.getDriver().quit();
        }
    }
}



