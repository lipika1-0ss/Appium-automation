package pages;

import org.openqa.selenium.WebElement;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Statictics extends BasePage {

    // Swipe and scroll elements
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View")
    public WebElement swipeleft;

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.widget.ScrollView")
    public WebElement scroll1;

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View")
    public WebElement swipdown;

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.widget.ScrollView")
    public WebElement swipeup;

    // Month buttons
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"RIDE STATS\nMarch\"]")
    private WebElement clickMarch;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"MARCH\"]")
    private WebElement clickmarch;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"FEBRUARY\"]")
    private WebElement clickfebruary1;

    @AndroidFindBy(accessibility = "JANUARY")
    private WebElement clickjan;

    @AndroidFindBy(accessibility = "DONE")
    private WebElement done;

    // March stats
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"TOP SPEED\n133\nkm/h\"]")
    private WebElement clickmarchtopspeed;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"EFFICIENCY\n58\nWh/km\"]")
    private WebElement clickmarchEfficiency;

    // Current month stats
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"TOP SPEED\n155\nkm/h\"]")
    private WebElement clicktopspeed;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"EFFICIENCY\n59\nWh/km\"]")
    private WebElement efficiency;

    // January stats
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"TOP SPEED\n121\nkm/h\"]")
    private WebElement clicktopspeed1;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"EFFICIENCY\n67\nWh/km\"]")
    private WebElement clickefficency;

    // Actions
    public void clickMARCH() {
        clickMarch.click();
    }

    public void clickMonth() {
        clickmarch.click();
    }

    public void clickDone() {
        done.click();
    }

    public void setTopSpeed() {
        clicktopspeed.click();
    }

    public void setEfficiency() {
        efficiency.click();
    }

    public void clickFebruary() {
        clickfebruary1.click();
    }

    public void clickJanuary() {
        clickjan.click();
    }

    public void setJanTopSpeed() {
        clicktopspeed1.click();
    }

    public void setJanEfficiency() {
        clickefficency.click();
    }

    public void setMarchTopSpeed() {
        clickmarchtopspeed.click();
    }

    public void setMarchEfficiency() {
        clickmarchEfficiency.click();
    }
}




