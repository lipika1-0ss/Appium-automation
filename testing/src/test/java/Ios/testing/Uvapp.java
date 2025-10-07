package Ios.testing;

import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.ios.options.XCUITestOptions;

public class Uvapp {

	@Test	
public void IosTest()
{
		XCUITestOptions options = new XCUITestOptions();
		 options.setDeviceName("iPhone 15 Plus");
//options.setApp("/Users/apple/Downloads/UvRunner.app");
//options.setApp("/Users/apple/Downloads/Runner 2.app");
//options.setApp("/Users/apple/Downloads/Runner 5.app");
options.setApp("/Users/apple/Downloads/Runner 10.app");
		 //options.setApp("/Users/apple/Downloads/Runner 9.app");
		options.setPlatformVersion("17.0");
		options.setWdaLaunchTimeout(Duration.ofSeconds(20));

}
	
}
