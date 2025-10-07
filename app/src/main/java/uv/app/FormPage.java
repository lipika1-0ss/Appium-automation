package uv.app;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;


public class FormPage   {
	
	public IOSDriver driver;
	
	
	public FormPage(IOSDriver driver)
	{
		
		this.driver=driver; 
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	

	@iOSXCUITFindBy(accessibility="Allow")
	//driver.findElement(AppiumBy.accessibilityId("Allow")).click();
	private WebElement locationAccess;
	
	@iOSXCUITFindBy(accessibility="Get Started")
	//driver.findElement(AppiumBy.accessibilityId("Get Started")).click();
	private WebElement started;
	
	
	@iOSXCUITFindBy(accessibility="Phone Number")
	//WebElement number = driver.findElement(AppiumBy.accessibilityId("Phone Number"));
	//number.sendKeys("7439630298");
     private WebElement Number;
	
	
	@iOSXCUITFindBy(accessibility="Continue")
	
	//driver.findElement(AppiumBy.accessibilityId("Continue")).click();
	private WebElement Remains;
	
	@iOSXCUITFindBy(accessibility="Continue")
	private WebElement Ready;
	
	
	//driver.findElement(AppiumBy.accessibilityId("Continue")).click();
	@iOSXCUITFindBy(accessibility="FINISH")
	private WebElement Finish;
	
	//driver.findElement(AppiumBy.accessibilityId("FINISH")).click();
	
	
	
	
	public void setlocationAccess()
	{
	
		locationAccess.click();

	}
	
public void setstarted() {

	started.click();

}

public void setNumber(String number)
{

Number.sendKeys( number);
}
public void setRemains() {
	Remains.click();
	
	
}
public void setready()
{
	 Ready.click();

}



public void setFinish()
{  
	Finish.click();
}

}

