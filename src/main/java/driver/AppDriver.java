package driver;

import io.appium.java_client.AppiumDriver;

public class AppDriver {
    //Provides a single driver instance throughout the test execution.

    // ThreadLocal to store driver instance per thread
    private static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static void setDriver(AppiumDriver driverInstance) {
        driver.set(driverInstance);
    }

    public static AppiumDriver getDriver() {
        return driver.get();
    }
}



