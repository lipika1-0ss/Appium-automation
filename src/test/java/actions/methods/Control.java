package actions.methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.Utils;
import driver.AppDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import pageobjects.Controllocators;

public class Control extends BasePage{
	//public AndroidDriver driver;

	

	
	@AndroidFindBy(xpath = Controllocators.SW_STRING)
    public WebElement swipeArea;
       
	//
	
	
	@AndroidFindBy(uiAutomator = Controllocators.SW_STRING1)
    public WebElement swipeupElement;
	
	
	@AndroidFindBy(xpath = Controllocators.TRACTION_CONTROL)
    private WebElement tractionControl;
	
	@AndroidFindBy(accessibility = Controllocators.CONSOL_STRING)
	    private WebElement consoleButton;
	
	@AndroidFindBy(accessibility = Controllocators.ACWS_STRING)
	    private WebElement acws;
	
	
	@AndroidFindBy(xpath=  Controllocators.VIOLETTE_STRING)
    private WebElement violette;
	
	 @AndroidFindBy(accessibility = Controllocators.CRASH_ALERT_STRING)
	    private WebElement crashAlert;
	 
	 
	 @AndroidFindBy (uiAutomator=  Controllocators.IMAGE_VIEW)
	    private WebElement editcontact;
	 
	 @AndroidFindBy (accessibility=  Controllocators.DEK_STRING)
	    private WebElement deltaWatch;
	 
	 
	 @AndroidFindBy(xpath=Controllocators.REGEN_STRING)
	 public WebElement Regen;
	 
	 @AndroidFindBy(xpath=Controllocators.ABS_STRING)
	 		
	 public WebElement ABS;
	 
	 
	 @AndroidFindBy(xpath=Controllocators.REAR_ABS_STRING)
		
	 public WebElement RearAbs;
	 
	 @AndroidFindBy(xpath=Controllocators.ALLOW_BUTTON)
     public WebElement allowButton;

     @AndroidFindBy(accessibility=Controllocators.CONTROLS_STRING)
     private WebElement verElement;

     @AndroidFindBy(accessibility=Controllocators.READY_STRING)
       private WebElement ready;

       @AndroidFindBy(accessibility=Controllocators.TRIPS_STRING)
       private WebElement tripsTab;

       @AndroidFindBy(uiAutomator =Controllocators.RESET_STRING)
       private WebElement trips1;
       
       @AndroidFindBy(xpath=Controllocators.RESET_BUTTON1)
       private WebElement resetButtons;
	   
       @AndroidFindBy(uiAutomator=Controllocators.RESET_BUTTON)
       public WebElement trips2;
       

       @AndroidFindBy(uiAutomator=Controllocators.RESET_BUTTON2)
       public WebElement trips3;

       @AndroidFindBy(uiAutomator=Controllocators.RADAR_STRING)
    public WebElement radar;

    @AndroidFindBy(uiAutomator=Controllocators.PARR_STRING)
                public WebElement parallax;

@AndroidFindBy(uiAutomator=Controllocators.NIGHT_STRING)
                public WebElement nightmode;
               
       


@AndroidFindBy(uiAutomator=Controllocators.AUTO_STRING)
                    
        private WebElement Automode;
  
        @AndroidFindBy(uiAutomator=Controllocators.DAY_STRING)
                        private WebElement Daymode;

  @AndroidFindBy(xpath=Controllocators.B_STRING)
            
        
            private WebElement bluetooth;

@AndroidFindBy(accessibility="Performance")
private WebElement performance;
   
@AndroidFindBy(xpath="//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[5]")
public WebElement swipedown;


	 

public String getControlText(String expectedMessage) {
    return getTextAndVerify(verElement, expectedMessage, "CONTROL text is incorrect");
}

public String getReadyText(String expectedMessage) {
    return getTextAndVerify(ready, expectedMessage, "READY text is incorrect");
}

public String getperformanceText(String expectedMessage) {
    return getTextAndVerify( performance,expectedMessage, "performance text is incorrect");
}





// public String getHillholdText(String expectedMessage ){
// return getTextAndVerify( hillhold ,expectedMessage, "HILL HOLD text is incorrect");

// }
public String getrearabstext(String expectedMessage ){
return getTextAndVerify( RearAbs,expectedMessage, "rearabs text is incorrect");

}

public String getvioletteText(String expectedMessage ){
return getTextAndVerify(violette,expectedMessage, "Violette  text is incorrect");

}


public String getcrashalertText(String expectedMessage ){
return getTextAndVerify(crashAlert,expectedMessage, "crashAlert  text is incorrect");

}





// public String getActivityText(String expectedMessage ){
// return getTextAndVerify(Activities,expectedMessage, "Activity  text is incorrect");

// }
// public String getDeltawaitcg(String expectedMessage ){
// return getTextAndVerify(deltawatchindication,expectedMessage, "deltawatchindication  text is incorrect");

//}




	
	public void toggleHillHold() {
        WebElement hillHold = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.ImageView[@content-desc=\"HILL HOLD\"]")));
        if ("false".equals(hillHold.getAttribute("checked"))) {
            hillHold.click();
            System.out.println("Hill Hold enabled.");
        } else {
            System.out.println("Hill Hold already ON.");
        }
        }
	
	public void toggleABSOrRearABS() {
	    try {
	        if (RearAbs.isDisplayed()) {
	            Utils.safeClick(RearAbs);
	            System.out.println("Rear ABS toggled.");
	        }
	    } catch (Exception e) {
	        try {
	            if (ABS.isDisplayed()) {
	                Utils.safeClick(ABS);
	                System.out.println("ABS toggled.");
	            }
	        } catch (Exception ex) {
	            System.out.println("Neither ABS nor Rear ABS found.");
	        }
	    }
	}
      
        
        
        
        public void toggleTractionControl() throws InterruptedException {
            for (int i = 0; i < 3; i++) {
                tractionControl.click();
                Thread.sleep(2000);
                
            }
            System.out.println("Traction Control toggled across levels.");
        }
        
        public void getclickviolette() {
            WebDriverWait wait = new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(20));
            WebElement violetteBtn = wait.until(ExpectedConditions.elementToBeClickable(violette));
            violetteBtn.click();
            System.out.println("Clicked on Violette");
        }

      

        public void openCrashAlertFlow() {
              WebDriverWait wait = new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(30));
               WebElement crashElement= wait.until(ExpectedConditions.elementToBeClickable(crashAlert));
           crashElement.click(); 
           
            editcontact.click();
            //alloWebElement.click();
            
            //navigaElement.click();

            AppDriver.getDriver().navigate().back();
        
            //AppDriver.getDriver().navigate().back();
        }
        
        public void handleACWS() {
            acws.click();
            AppDriver.getDriver().navigate().back();


             WebDriverWait wait = new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(30));
               WebElement dElement= wait.until(ExpectedConditions.elementToBeClickable(deltaWatch));

           dElement.click();
            
            AppDriver.getDriver().navigate().back();
        }
        
        public void handleTripsReset()  {
            tripsTab.click();

        }
public void trip1()
{
    trips1.click(); 
    

}


public void tripsclick()
{
 resetButtons.click();
}
public void trip2()
{
trips2.click();

}
public void trip3 ()
{
trips3.click();
}


                // Read state from content-desc (can change to "text"/"checked" if needed)
               
        
        
        
        public void selectRadarOrParallaxTheme() {
            consoleButton.click();
            System.out.println("Console button clicked. Waiting for themes to load...");

try {
        // Wait up to 5 seconds for Radar theme
        WebElement radarTheme = wait.until(ExpectedConditions.visibilityOf(radar));
if (radarTheme.isDisplayed()) {
            Utils.safeClick(radarTheme);
            System.out.println("✅ Radar theme selected successfully!");
            
        }
        } catch (TimeoutException e) {
        System.out.println("Radar theme not found, trying Parallax...");
    }
    try {
        // Wait up to 5 seconds for Parallax theme
        WebElement parallaxTheme = wait.until(ExpectedConditions.visibilityOf(parallax));
        if (parallaxTheme.isDisplayed()) {
            Utils.safeClick(parallaxTheme);
            System.out.println("✅ Parallax theme selected successfully!");
        
        }
    } catch (TimeoutException e) {
        System.out.println("⚠️ Parallax theme not found.");
    }

}

        
        
        public void selectDayAutoOrNightMode()  {
try {
        WebElement day = wait.until(ExpectedConditions.visibilityOf(Daymode));
        Utils.safeClick(day);
        System.out.println("✅ Day Mode selected successfully!");
        
    } catch (TimeoutException e) {
        System.out.println("Day Mode not found, trying Auto Mode...");
    }


    try {
        WebElement auto = wait.until(ExpectedConditions.visibilityOf(Automode));
        Utils.safeClick(auto);
        System.out.println("✅ Auto Mode selected successfully!");
        
    } catch (TimeoutException e) {
        System.out.println("Auto Mode not found, trying Night Mode...");
    }


    try {
        WebElement night = wait.until(ExpectedConditions.visibilityOf(nightmode));
        Utils.safeClick(night);
        System.out.println("✅ Night Mode selected successfully!");
        
    } catch (TimeoutException e) {
        System.out.println("⚠️ Night Mode not found.");
    }

    
    



    
 
}
public void BLUETOOTH()
{

 bluetooth.click();
 AppDriver.getDriver().navigate().back();
}

}
         

    
        
