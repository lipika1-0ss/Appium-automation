package tests;


import org.testng.annotations.Test;

import base.BaseTest;
import base.Utils;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.OnboardingScreen;

public class OnBoardingTest extends BaseTest {
 
    @Test(priority = 1, description = "Verifying Onboarding process")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case description: Verify onboarding page")
    @Story("Story Name: To check click action swipe action")
    public void Login() throws InterruptedException {
        

        OnboardingScreen onboarding = new OnboardingScreen(); // ✅ FIXED
       
    
       onboarding.setstarted();
       
        onboarding.setEntername();
       
        onboarding.setNumber("7439630298");
      
        onboarding.setremains();
        Thread.sleep(9000);      
        onboarding.Setremains2();
      
          
         // Make sure your utils class has this constructor
        Utils.swipeElement(onboarding.Swipe, "up", 0.75);

        //for (int i = 0; i < 4; i++) {
          //  onboarding.SetNext();
       // }

        //onboarding.SetFinish();
    }
}

