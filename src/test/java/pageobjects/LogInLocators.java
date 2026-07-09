package pageobjects;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class LogInLocators {


   public By GetStarted() {
    return AppiumBy.accessibilityId("Get Started");
}


public By PhonenumberFieldBy() {
    return By.xpath("//android.widget.EditText");
 
    }


public By ContinueBy() {
    return AppiumBy.accessibilityId("Continue");

}
public By otpBy() {
    return By.xpath("(//android.widget.EditText)[0]");

}
public By Otp_continue() {
    return AppiumBy.accessibilityId("Continue");


}
}
  


