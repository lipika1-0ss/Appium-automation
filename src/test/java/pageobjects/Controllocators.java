package pageobjects;

public class Controllocators {


public static final String SW_STRING="//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View";
public static final String SW_STRING1="new UiSelector().className(\"android.widget.ScrollView\")";
public static final String TRACTION_CONTROL="//android.widget.ImageView[@content-desc=\"TC\"]";

public static final String CONSOL_STRING="Console";
public static final String ACWS_STRING="A.C.W.S";
public static final String VIOLETTE_STRING="//android.view.View[@content-desc=\"Violette\"]";
public static final String CRASH_ALERT_STRING="CRASH ALERT";
public static final String IMAGE_VIEW =
        "new UiSelector().className(\"android.widget.ImageView\").instance(1)";
   public static final String  DEK_STRING="DELTA WATCH";   
   public static final String  REGEN_STRING="//android.widget.SeekBar[contains(@content-desc,'%')]"; 
   public static final String ABS_STRING="//android.widget.ImageView[@content-desc=\"ABS\"]";
   public static final String REAR_ABS_STRING="//android.widget.ImageView[@content-desc=\"REAR ABS\"]";
   public static final String ALLOW_BUTTON="//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]";
    public static final String CONTROLS_STRING="CONTROLS";
    public static final String READY_STRING="READY";
    public static final String TRIPS_STRING="Trips";
    public static final String RESET_STRING="new UiSelector().description(\"Reset\").instance(0)";
   
public static final String RESET_BUTTON1="//android.view.View[@content-desc=\"Reset\"]";

 public static final String RESET_BUTTON="new UiSelector().description(\"Reset\").instance(1)";
public static final String RESET_BUTTON2="new UiSelector().description(\"Reset\").instance(2)";
public static final String RADAR_STRING="//android.widget.ImageView[@content-desc=\"Radar\"]";
public static final String PARR_STRING="""
                                       new UiSelector().description("PARALLAX
                                       THEME")""" //
;
public static final String NIGHT_STRING="""
                                        new UiSelector().description("RADAR
                                        THEME")""" //
;
public static final String AUTO_STRING="""
                                       new UiSelector().description("AUTO
                                       MODE")""" //
;
public static final String DAY_STRING="""
                                      new UiSelector().description("DAY
                                      MODE")""" //
;
public static final String B_STRING="""
                                    //android.view.View[@content-desc="Bluetooth
                                    Disconnected"]""" //
;

}




