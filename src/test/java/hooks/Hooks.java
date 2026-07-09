package hooks;

import java.io.IOException;
import java.net.URISyntaxException;

import base.AppData;
import driver.AppDriver;
import driver.AppFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;

public class Hooks {

    public static String lastExecutedScenarioName;

    @BeforeAll
    public static void beforeAll() {

        System.out.println("===== BEFORE ALL =====");

        if (AppData.isCloud.contains("false")) {
            // base.AppiumServer.start();
        }
    }

    @Before
    public void setup() throws IOException, URISyntaxException {

        System.out.println("Launching app...");

        AppFactory.launchApp();
    }

    @After
    public void tearDown(Scenario scenario) {

        lastExecutedScenarioName = scenario.getName();

        System.out.println("Executed Scenario: " + lastExecutedScenarioName);
        System.out.println("Scenario Status : " + scenario.getStatus());

        if (AppDriver.getDriver() != null) {
            AppDriver.getDriver().quit();
            System.out.println("Driver closed successfully.");
        }

        System.out.println("Scenario execution completed.");
    }

    @AfterAll
    public static void afterAll() {

        System.out.println("===== AFTER ALL EXECUTED =====");

        if (AppData.isCloud.contains("false")) {
            // base.AppiumServer.stop();
        }

        try {

            ProcessBuilder generateBuilder = new ProcessBuilder(
                    "/opt/homebrew/bin/allure",
                    "generate",
                    "allure-results",
                    "-o",
                    "allure-report",
                    "--clean"
            );

            generateBuilder.inheritIO();

            Process generateProcess = generateBuilder.start();
            generateProcess.waitFor();

            ProcessBuilder openBuilder = new ProcessBuilder(
                    "/opt/homebrew/bin/allure",
                    "open",
                    "allure-report"
            );

            openBuilder.inheritIO();
            openBuilder.start();

            System.out.println("Allure report opened successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



