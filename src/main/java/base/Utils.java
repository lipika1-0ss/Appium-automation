package base;

import java.io.File;
import java.io.FileReader;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import driver.AppDriver;

public class Utils {

    // ---------- WAIT ----------

    public static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(AppDriver.getDriver(), Duration.ofSeconds(seconds));
    }

    // ---------- WAIT FOR WEBELEMENT ----------

    public static void waitForElementVisible(WebElement element) {
        getWait(70).until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForElementClickable(WebElement element) {
        getWait(50).until(ExpectedConditions.elementToBeClickable(element));
    }

    // ---------- WAIT FOR BY ----------

    public static WebElement waitForElementVisible(By locator) {
        return getWait(50).until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementClickable(By locator) {
        return getWait(70).until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    // ---------- GET ELEMENT ----------

    public static WebElement getElement(By locator) {
        return waitForElementVisible(locator);
    }

    // ---------- SEND KEYS ----------

    public static void sendKeys(WebElement element, String value) {
        waitForElementVisible(element);
        element.clear();
        element.sendKeys(value);
    }

    public static void sendKeys(By locator, String value) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(value);
    }

    // ---------- SAFE CLICK ----------

    public static void safeClick(WebElement element) {
        try {
            waitForElementClickable(element);
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) AppDriver.getDriver()).executeScript(
                    "mobile: clickGesture",
                    ImmutableMap.of(
                            "elementId",
                            ((RemoteWebElement) element).getId()));
        }
    }

    public static void safeClick(By locator) {
        WebElement element = waitForElementClickable(locator);

        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) AppDriver.getDriver()).executeScript(
                    "mobile: clickGesture",
                    ImmutableMap.of(
                            "elementId",
                            ((RemoteWebElement) element).getId()));
        }
    }

    // ---------- SWIPE ----------

    public static void swipeElement(WebElement element, String direction, double percent) {

        ((JavascriptExecutor) AppDriver.getDriver()).executeScript(
                "mobile: swipeGesture",
                ImmutableMap.of(
                        "elementId", ((RemoteWebElement) element).getId(),
                        "direction", direction,
                        "percent", percent));
    }
    public static void swipeElement(By locator, String direction, double percent) {

    WebElement element = waitForElementVisible(locator);

    ((JavascriptExecutor) AppDriver.getDriver()).executeScript(
            "mobile: swipeGesture",
            ImmutableMap.of(
                    "elementId", ((RemoteWebElement) element).getId(),
                    "direction", direction,
                    "percent", percent));
}

    

    // ---------- SCROLL ----------

    public static void scrollElement(WebElement element, String direction, double percent) {

        ((JavascriptExecutor) AppDriver.getDriver()).executeScript(
                "mobile: scrollGesture",
                ImmutableMap.of(
                        "elementId", ((RemoteWebElement) element).getId(),
                        "direction", direction,
                        "percent", percent));
    }

    // ---------- DRAG ----------

    public static void dragElement(WebElement element, String direction, double percent) {

        ((JavascriptExecutor) AppDriver.getDriver()).executeScript(
                "mobile: scrollGesture",
                ImmutableMap.of(
                        "elementId", ((RemoteWebElement) element).getId(),
                        "direction", direction,
                        "percent", percent));
    }

    // ---------- VERIFY TEXT ----------

    public static void verifyText(String actualText, String expectedText, String errorMsg) {

        actualText = actualText
                .replaceAll("[\\n\\r]+", " ")
                .replaceAll("\\s+", " ")
                .trim();

        expectedText = expectedText
                .replaceAll("\\s+", " ")
                .trim();

        System.out.println("Actual Text : " + actualText);
        System.out.println("Expected Text : " + expectedText);

        Assert.assertEquals(actualText, expectedText, errorMsg);
    }

    // ---------- JSON DATA ----------

    public static String getJsonData(String fileName, String key) {

    String path = "src/test/resources/Testdata/" + fileName + ".json";

    try {

        System.out.println("JSON PATH : " + path);

        File file = new File(path);

        System.out.println("FILE EXISTS : " + file.exists());
        System.out.println("FILE SIZE : " + file.length());

        JsonObject jsonObject = JsonParser.parseReader(
                new FileReader(file)
        ).getAsJsonObject();

        System.out.println("JSON OBJECT : " + jsonObject);

        return jsonObject.get(key).getAsString();

    } catch (Exception e) {
        throw new RuntimeException("Unable to read JSON data: " + e.getMessage());
    }
}

}


