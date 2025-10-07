package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.Utils;
import driver.AppDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Control extends BasePage{
	public AndroidDriver driver;

	

	
	@AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View")
    public WebElement swipeArea;
	
	@AndroidFindBy(xpath = "//android.view.View[@content-desc='Trips']")
	    private WebElement tripsTab;
	
	@AndroidFindBy(xpath = "//android.widget.SeekBar[@content-desc='0%']")
    private WebElement swipeDownElement;
	
	
	@AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='TC']")
    private WebElement tractionControl;
	
	@AndroidFindBy(accessibility = "Console")
	    private WebElement consoleButton;
	
	@AndroidFindBy(accessibility = "A.C.W.S")
	    private WebElement acws;
	
	
	@AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Violette \"]")
    private WebElement violette;
	
	 @AndroidFindBy(accessibility = "CRASH ALERT")
	    private WebElement crashAlert;
	 
	 
	 @AndroidFindBy (xpath = "//android.view.View[contains(@content-desc,'EMERGENCY CONTACTS')]//android.widget.ImageView\n" + //
                 "")
                 
	    private WebElement editcontact;
	 
	 @AndroidFindBy (xpath = "//android.widget.ImageView[@content-desc='DELTA WATCH']")
	    private WebElement deltaWatch;
	 
	 
	 @AndroidFindBy(xpath="//android.widget.SeekBar[contains(@content-desc,'%')]")
	 public WebElement Regen;
	 
	 @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"ABS\"]" )
	 		
	 public WebElement ABS;
	 
	 
	 @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"REAR\n"
	 		+ "ABS\"]" )
		
	 public WebElement RearAbs;
	 
	 @AndroidFindBy(xpath="//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")
     public WebElement alloWebElement;

     @AndroidFindBy(accessibility="CONTROLS")
     private WebElement verElement;

     @AndroidFindBy(accessibility="READY")
       private WebElement ready;


       @AndroidFindBy(xpath="(//android.widget.Button[@content-desc=\"Reset\"])[1]")
       public WebElement trips1; 


       @AndroidFindBy(accessibility="Reset")
       public WebElement resetButtons;

     
	 
	 

public String getControlText(String expectedMessage) throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    wait.until(ExpectedConditions.visibilityOf(verElement));
    Thread.sleep(1000); // Preferably replaced by better waits
 
    // Try to get the text from the attribute instead of getText()
    String countryValueText = verElement.getAttribute("content-desc");
 
    // Fallback: try "text" if contentDescription is null or empty
    if (countryValueText == null || countryValueText.isEmpty()) {
        countryValueText = verElement.getAttribute("text");
    }
 
    verifyText(countryValueText, expectedMessage, "CONTROL text is incorrect");
    return countryValueText;
}

public String getReadyText(String expectedMessage) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    wait.until(ExpectedConditions.visibilityOf(ready));

    // Try content-desc first
    String readyValueText = ready.getAttribute("content-desc");

    // Fallback to text if empty
    if (readyValueText == null || readyValueText.isEmpty()) {
        readyValueText = ready.getAttribute("text");
    }

    // Verify text matches expectation
    verifyText(readyValueText, expectedMessage, "Ready text is incorrect");

    return readyValueText;
}







	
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
            WebDriverWait wait = new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(10));
            WebElement violetteBtn = wait.until(ExpectedConditions.elementToBeClickable(violette));
            violetteBtn.click();
            System.out.println("Clicked on Violette");
        }

      

        public void openCrashAlertFlow() {
              WebDriverWait wait = new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(10));
               WebElement crashElement= wait.until(ExpectedConditions.elementToBeClickable(crashAlert));
           crashElement.click(); 
           
            editcontact.click();
            //alloWebElement.click();
            
            //navigaElement.click();

            AppDriver.getDriver().navigate().back();
        
            AppDriver.getDriver().navigate().back();
        }
        
        public void handleACWS() {
            acws.click();
            AppDriver.getDriver().navigate().back();


             WebDriverWait wait = new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(10));
               WebElement dElement= wait.until(ExpectedConditions.elementToBeClickable(deltaWatch));

           dElement.click();
            
            AppDriver.getDriver().navigate().back();
        }
        
        public void handleTripsReset() throws InterruptedException {
            tripsTab.click();

        }
public void trips()
{
    trips1.click(); 
    

}


public void tripsclick()
{
 resetButtons.click();
}



                // Read state from content-desc (can change to "text"/"checked" if needed)
               
        
        
        
        public void selectRadarOrParallaxTheme() {
            consoleButton.click();
            try {
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//android.view.View[@content-desc='RADAR\nTHEME']"))).click();
            } catch (TimeoutException e) {
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//android.view.View[@content-desc='PARALLAX\nTHEME']"))).click();
                } catch (TimeoutException ignored) {
                    System.out.println("Theme not found.");
                }
            }
        }
        
        public void toggleModes() {
        	List<WebElement> views = driver.findElements(By.className("android.view.View"));
        	for (WebElement el : views) {
        	    String desc = el.getAttribute("content-desc");
        	    if (desc != null && desc.toUpperCase().contains("MODE")) {
        	        System.out.println("Found mode: " + desc);
        	    }
        	}

            }
        }
