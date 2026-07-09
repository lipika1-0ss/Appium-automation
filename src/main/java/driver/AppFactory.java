package driver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;
import java.net.MalformedURLException;

import java.net.URISyntaxException;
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
//Creates Android or iOS driver based on the platform.
	
	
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
        private static void clearAppData(String packageName) throws IOException, InterruptedException {
        String command = "adb shell pm clear " + packageName;
        Process process = Runtime.getRuntime().exec(command);
        process.waitFor();
        System.out.println("✅ Cleared app data for: " + packageName);
    }


    private static void android_launchApp() throws IOException, URISyntaxException {

        //browserstackOptions = getBrowserstackOptions()
    	Properties prop = new Properties() ;
        String path = System.getProperty("user.dir")
        + "/src/test/java/Properties/Config.properties";
        FileInputStream file = new FileInputStream(path);
prop.load(file);

    	
    	Log =LogManager.getLogger(AppFactory.class);
    	 Log.info("🚀 Log4j2 Initialized Successfully!");
         String packageName = prop.getProperty("appPackage"); // make sure this key exists in your Config.properties
         if (packageName != null && !packageName.isEmpty()) {
             try {
                 clearAppData(packageName);
            } catch (Exception e) {
                Log.warn("⚠️ Failed to clear app data: " + e.getMessage());
            }
         } else {
             Log.warn("⚠️ appPackage not found in Config.properties — skipping clear data step.");
         }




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
    public static void launchApp() throws IOException ,URISyntaxException{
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



       

        
			
