package driver;

import io.appium.java_client.AppiumDriver;

public class AppDriver {

    // ThreadLocal to store driver instance per thread
    private static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static void setDriver(AppiumDriver driverInstance) {
        driver.set(driverInstance);
    }

    public static AppiumDriver getDriver() {
        return driver.get();
    }
}



