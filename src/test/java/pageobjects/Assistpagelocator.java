package pageobjects;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class Assistpagelocator {


public By assist() {
    return By.xpath("//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.widget.ImageView[4]");
}

public By feedback() {
    return AppiumBy.accessibilityId("Feedback");
}

public By description() {
    return By.xpath("//android.widget.EditText");
}

public By reportIssue() {
    return AppiumBy.accessibilityId("Report Issue");
}

public By privacy() {
    return AppiumBy.accessibilityId("Privacy");
}

public By privacyNotice() {
    return AppiumBy.accessibilityId("Privacy Notice");
}

public By terms() {
    return AppiumBy.accessibilityId("Terms & Conditions");
}

public By userManual() {
    return AppiumBy.accessibilityId("User's Manual");
}

public By lockdown() {
    return AppiumBy.accessibilityId("Lockdown");
}

public By roadsideAssist() {
    return AppiumBy.accessibilityId("Roadside Assist");
}

public By uvSquadron() {
    return AppiumBy.accessibilityId("UV Squadron");
}

public By contactUs() {
    return AppiumBy.accessibilityId("Contact Us");
}


//Store UI locators only.
//     public static final String ASSIST_CLICK ="//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.widget.ImageView[4]";
//             ;
            

//     public static final String FEEDBACK_CLICK =
//             "Feedback";


//     public static final String DESCRIPTION_CLICK =
//             "//android.widget.EditText";

   

//     public static final String SUBMIT_CLICK = "//android.widget.Button[@content-desc=\"Report Issue\"]";
//      public static final String PRIV_STRING="Privacy";
//      public static final String TERMS_STRING="Privacy Notice";
//      public static final String PRIVACY_STRING="Terms & Conditions";
   
// public static final String USER_MANUAL_CLICK = "//android.view.View[@content-desc=\"User's Manual\"]";
// public static final String LOCKDOWN_CLICK = "//android.view.View[@content-desc=\"Lockdown\"]";
// public static final String ROADSIDEASSIST_CLICK = "Roadside Assist";
// public static final String UVSQUADRON_CLICK = "UV Squadron";
// public static final String CONTACTUS_CLICK = "Contact Us";

 }