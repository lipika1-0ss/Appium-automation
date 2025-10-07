package driver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.SkipException;

import base.AppData;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.ios.IOSDriver;

public class AppFactory {

	
	
  static AppiumDriver driver;
  public static Logger Log;
  public String lastExecutedMethodName; 
    static HashMap<String, Object> browserstackOptions = new HashMap<String, Object>();

    private static HashMap<String, Object> getBrowserstackOptions(){
        browserstackOptions.put("userName","sunilpatro1");
        browserstackOptions.put("accessKey","DnNLxup5pnCdArXtxkiX");
        browserstackOptions.put("appiumVersion", "2.4.1");
        return browserstackOptions;
    }

    private static void android_launchApp() throws IOException {

        //browserstackOptions = getBrowserstackOptions();
    	Properties prop = new Properties() ;
    	FileInputStream file = new FileInputStream("/Users/APP4.0/Uvapp4.0/uvapp/src/test/java/Properties/Config.properties");
    	prop.load(file);
    	Log =LogManager.getLogger(AppFactory.class);
    	 Log.info("🚀 Log4j2 Initialized Successfully!");
        UiAutomator2Options options = new UiAutomator2Options();
        options.setCapability("platformName", prop.getProperty("platformName"));
        options.setPlatformVersion(prop.getProperty("platformVersion"));
        options.setDeviceName(prop.getProperty("deviceName"));  
        Log.info("Mobilename=" + prop.getProperty("deviceName"));
        options.setApp(prop.getProperty("app"));
        Log.info("App=" + prop.getProperty("app"));
        options.setCapability("noReset", true);
        Log.info("NoReset=true");
        options.setCapability("fullReset", false);
        Log.info("FullReset=false");
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Log.info("✅ Driver initialized successfully.");
        AppDriver.setDriver(driver);
        System.out.println("AndroidDriver is set");
        
    }


    
    private static void ios_launchApp() throws MalformedURLException, MalformedURLException {
    	XCUITestOptions options = new XCUITestOptions();
        //browserstackOptions = getBrowserstackOptions();

        if(AppData.isCloud.contains("false")){
            options.setDeviceName("iPhone 15")
                    .setPlatformVersion("17.2")
                    .setBundleId("com.saucelabs.mydemoapp.rn");
                    options.setApp("/Users/apple/Downloads/Runner.app");
                    options.setPlatformVersion("17.0");
                    options.setWdaLaunchTimeout(Duration.ofSeconds(20));
                    options.setCapability("noReset", true);
           		 options.setCapability("fullReset", false);
           		
           		driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
           	
       		
           	
        }
    }
        
    
		
			
   

    
    
    public static void launchApp() throws IOException {
    	System.out.println("entering into launchapp");
        if(AppData.platform.contains("ios")){
            ios_launchApp();
            System.out.println("iOS launched...");
        }else
            if(AppData.platform.contains("android")){
                android_launchApp();
                System.out.println("Android launched...");
            }else
            	 throw new SkipException("Enter valid platform value, android/ios");
    }  
    }

           
               
    





       

        
			
