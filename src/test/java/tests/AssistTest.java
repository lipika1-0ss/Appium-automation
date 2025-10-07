package tests;




import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.Assist;


public class AssistTest extends BaseTest {
	
	
	
	private static final Logger logger = LogManager.getLogger(AssistTest.class);

 
    @Test(priority = 1, description = "Verify Assit and feedback functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Navigate to Assist and"+ " verify interactions")
    @Story("assist feature validation")
    
    public void assistpage() throws InterruptedException {
    	  
    	Assist assist=new Assist();
    	assist.setclickassist();
    	assist.setclickFeedback();
    	assist.setclickDescription();
    	assist.setclickissues();
    	assist.setclickusermanual();
    	assist.setclicklockdown();
    	assist.setclickroadsideassist();
    	assist.setclickuvsquadron();
    	assist.setclickcontactus();
    	
    	
    	
    	
    	
    	
    }
}
