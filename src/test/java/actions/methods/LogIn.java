package actions.methods;

import base.Utils;
import pageobjects.LogInLocators;

public class LogIn {

  LogInLocators locator = new LogInLocators(); 
  
   public void clickGetStarted() {
        Utils.safeClick(locator.GetStarted());
    }
    public void clickPhonenumberField() {
        Utils.safeClick(locator.PhonenumberFieldBy());

}
public void sendPhonenumber() {
    Utils.sendKeys(locator.PhonenumberFieldBy(), Utils.getJsonData("LogIndata", "phonenumber"));


}

public void clickContinue() {
    Utils.safeClick(locator.ContinueBy());
}
public void clickotpField() {
    Utils.safeClick(locator.otpBy());
}
public void sendotp(){
    Utils.sendKeys(locator.otpBy(), Utils.getJsonData("LogIndata", "otp"));
}
public void clickOtpContinue() {
    Utils.safeClick(locator.Otp_continue());

}
}

