package runner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//Starts Cucumber execution.

@CucumberOptions(
        features = "src/test/Features",
        glue = {"stepdefinitions","hooks"},
         plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)

public class TestRunner extends AbstractTestNGCucumberTests {



}
