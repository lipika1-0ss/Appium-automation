package hooks;

import java.io.IOException;
import java.net.URISyntaxException;

import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import base.AppData;
import driver.AppDriver;
import driver.AppFactory;

public class BaseTest {
	//Contains common setup functionality shared by tests.
	 public String lastExecutedMethodName; 
	 @BeforeClass(alwaysRun = true)
	    public void launchApp() throws IOException, URISyntaxException{
	        System.out.println("before method");
	        AppFactory.launchApp();
	       // base.AppiumServer.start();
	    }
	 
	 @AfterMethod(alwaysRun = true)
	    public void logLastMethodName(ITestResult result) {
	        lastExecutedMethodName = result.getMethod().getMethodName();
	        System.out.println("Executed Method: " + lastExecutedMethodName);
	    }
	 
	 
	 @BeforeSuite
	    public void serverStart() {
	        System.out.println("before suite");
	        if(AppData.isCloud.contains("false")){
	           // base.AppiumServer.start();
	        }
	    }
	 
	 @AfterClass(alwaysRun = true)
	    public void tearDown() {
	        if (AppDriver.getDriver() != null) {
	        	  AppDriver.getDriver().quit();
	            System.out.println("Driver closed successfully.");
	        }
	        System.out.println("Test execution completed.");
	    }
	 @AfterSuite
	    public void serverStop(){
	       // base.AppiumServer.stop();
	    }
	
	 
	 
	 
	 @AfterSuite(alwaysRun = true)
	    public void generateAllureReport() {
	        try {
	            // Generate Allure report
	            ProcessBuilder generateBuilder = new ProcessBuilder("/opt/homebrew/bin/allure", "generate", "allure-results", "-o", "allure-report", "--clean");
	            generateBuilder.inheritIO();
	            Process generateProcess = generateBuilder.start();
	            generateProcess.waitFor();

	            // Open the Allure report
	            ProcessBuilder openBuilder = new ProcessBuilder("/opt/homebrew/bin/allure", "open", "allure-report");
	            openBuilder.inheritIO();
	            Process openProcess = openBuilder.start();
	            openProcess.waitFor();

	            System.out.println("Allure report served successfully");
	        } catch (IOException | InterruptedException e) {
	            System.err.println("Failed to serve Allure Report");
	            e.printStackTrace();
	            
	            
	        }
	 }
}
	        


	 
	 
	 
	


