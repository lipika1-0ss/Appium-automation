package pageobjects;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class Controllocators {

public By swString() {
    return By.xpath("//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View");
}

public By swString1() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.ScrollView\")");
}
public By controls() {
    return AppiumBy.accessibilityId("CONTROLS");
}
public By tractionControl() {
    return By.xpath("//android.widget.ImageView[@content-desc='TC']");
}

public By console() {
    return AppiumBy.accessibilityId("Console");
}
public By hillhold() {
    return By.xpath("//android.widget.ImageView[@content-desc='HILL HOLD']");
}
public By acws() {
    return AppiumBy.accessibilityId("A.C.W.S");
}

public By violette() {
    return By.xpath("//android.view.View[@content-desc='Violette']");
}

public By crashAlert() {
    return AppiumBy.accessibilityId("CRASH ALERT");
}

public By imageView() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.ImageView\").instance(1)");
}

public By deltaWatch() {
    return AppiumBy.accessibilityId("DELTA WATCH");
}

public By regen() {
    return By.xpath("//android.widget.SeekBar[contains(@content-desc,'%')]");
}

public By abs() {
    return By.xpath("//android.widget.ImageView[@content-desc='ABS']");
}

public By rearAbs() {
    return By.xpath("//android.widget.ImageView[@content-desc='REAR ABS']");
}

public By allowButton() {
    return By.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button']");
}

public By ready() {
    return AppiumBy.accessibilityId("READY");
}

public By trips() {
    return AppiumBy.accessibilityId("Trips");
}
public By performance() {
    return AppiumBy.accessibilityId("Performance");
}
public By reset() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Reset\").instance(0)");
}

public By resetButton1() {
    return By.xpath("//android.view.View[@content-desc='Reset']");
}

public By resetButton() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Reset\").instance(1)");
}

public By resetButton2() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Reset\").instance(2)");
}

public By radar() {
    return By.xpath("//android.widget.ImageView[@content-desc='Radar']");
}

public By parallaxTheme() {
    return By.xpath("//android.widget.ImageView[@content-desc='PARALLAX\\nTHEME']");
}

public By nightTheme() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"RADAR\\nTHEME\")");
}

public By autoMode() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"AUTO\\nMODE\")");
}

public By dayMode() {
    return AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"DAY\\nMODE\")");
}

public By bluetoothDisconnected() {
    return By.xpath("//android.view.View[@content-desc='Bluetooth Disconnected']");
}




//public static final String SW_STRING1="new UiSelector().className(\"android.widget.ScrollView\")";
// public static final String TRACTION_CONTROL="//android.widget.ImageView[@content-desc=\"TC\"]";

// public static final String CONSOL_STRING="Console";
// public static final String ACWS_STRING="A.C.W.S";
// public static final String VIOLETTE_STRING="//android.view.View[@content-desc=\"Violette\"]";
// public static final String CRASH_ALERT_STRING="CRASH ALERT";
// public static final String IMAGE_VIEW =
//         "new UiSelector().className(\"android.widget.ImageView\").instance(1)";
//    public static final String  DEK_STRING="DELTA WATCH";   
//    public static final String  REGEN_STRING="//android.widget.SeekBar[contains(@content-desc,'%')]"; 
//    public static final String ABS_STRING="//android.widget.ImageView[@content-desc=\"ABS\"]";
//    public static final String REAR_ABS_STRING="//android.widget.ImageView[@content-desc=\"REAR ABS\"]";
//    public static final String ALLOW_BUTTON="//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]";
//     //public static final String CONTROLS_STRING="CONTROLS";
//     public static final String READY_STRING="READY";
//     public static final String TRIPS_STRING="Trips";
//     public static final String RESET_STRING="new UiSelector().description(\"Reset\").instance(0)";
   
// public static final String RESET_BUTTON1="//android.view.View[@content-desc=\"Reset\"]";

//  public static final String RESET_BUTTON="new UiSelector().description(\"Reset\").instance(1)";
// public static final String RESET_BUTTON2="new UiSelector().description(\"Reset\").instance(2)";
// public static final String RADAR_STRING="//android.widget.ImageView[@content-desc=\"Radar\"]";
// public static final String PARR_STRING="""
//                                        new UiSelector().description("PARALLAX
//                                        THEME")""" //
// ;
// public static final String NIGHT_STRING="""
//                                         new UiSelector().description("RADAR
//                                         THEME")""" //
// ;
// public static final String AUTO_STRING="""
//                                        new UiSelector().description("AUTO
//                                        MODE")""" //
// ;
// public static final String DAY_STRING="""
//                                       new UiSelector().description("DAY
//                                       MODE")""" //
// ;
// public static final String B_STRING="""
//                                     //android.view.View[@content-desc="Bluetooth
//                                     Disconnected"]""" //
// ;

}




