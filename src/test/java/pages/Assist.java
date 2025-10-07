package pages;



import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import driver.AppDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Assist extends BasePage{
	

	
	
	@AndroidFindBy(xpath="//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.widget.ImageView[4]")
    public WebElement clickAssit;
	
	@AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Feedback\"]")
    public WebElement clickFeedback ;
	
	@AndroidFindBy(xpath = "//android.widget.EditText")
    public WebElement clickdescription;
	 
	@AndroidFindBy(accessibility = "Report Issue")
	public WebElement clickreportissue;
	
	
	
	@AndroidFindBy(accessibility = "User's Manual")
	public WebElement clickusermanual;
	
	
	@AndroidFindBy(accessibility = "Lockdown")
	public WebElement clicklockdown;
	
	@AndroidFindBy(accessibility = "Roadside Assist")
	public WebElement clickroadsideassist;
	
	
	@AndroidFindBy(accessibility = "UV Squadron")
	public WebElement clickuvSquadron;
	
	
	
	@AndroidFindBy(accessibility = "Contact Us")
	public WebElement clickcontactus;
	
	
	
	
	public void setclickassist()
	{
		
		clickAssit.click();
		
	}
	
	public void setclickFeedback()
	{
		clickFeedback .click();	
		
}
	public void setclickDescription()
	{
		
		clickdescription.click();
		clickdescription.sendKeys("ultraviolette test");
		
		
}
	public void setclickissues()
	{
		 wait.until(ExpectedConditions.elementToBeClickable(clickreportissue)).click();

	
	
}
	
	
	public void setclickusermanual() {
		
		wait.until(ExpectedConditions.elementToBeClickable( clickusermanual)).click();
		AppDriver.getDriver().navigate().back();
		
		
	}
	
	public void setclicklockdown() {
		
		
		wait.until(ExpectedConditions.elementToBeClickable(clicklockdown)).click();
		AppDriver.getDriver().navigate().back();
		
	}
	
	
	public void setclickroadsideassist() {
		
		
		wait.until(ExpectedConditions.elementToBeClickable(clickroadsideassist)).click();
	AppDriver.getDriver().navigate().back();
	AppDriver.getDriver().navigate().back();
	
	}
	
	
	
	public void setclickuvsquadron()
	{
		
		wait.until(ExpectedConditions.elementToBeClickable(clickuvSquadron)).click();
		AppDriver.getDriver().navigate().back();
	
	}
	
	public void setclickcontactus()
	{
		
		wait.until(ExpectedConditions.elementToBeClickable(clickcontactus)).click();
		AppDriver.getDriver().navigate().back();
		AppDriver.getDriver().navigate().back();
	
}
	
}
