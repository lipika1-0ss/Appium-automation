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

 }