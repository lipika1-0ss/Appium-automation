package actions.methods;

import org.openqa.selenium.WebElement;

import io.appium.java_client.pagefactory.AndroidFindBy;

public class OnboardingScreen extends BasePage {

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Get Started\"]")
    private WebElement getStartedButton;

    @AndroidFindBy(accessibility = "Allow")
    private WebElement locationAccess;

    @AndroidFindBy(xpath="//android.widget.EditText")
    private WebElement edittext;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement enternumber;

    @AndroidFindBy(accessibility = "Continue")
    private WebElement remains;

    @AndroidFindBy(accessibility = "Continue")
    private WebElement remains2;

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ScrollView")
    public WebElement Swipe;

    @AndroidFindBy(accessibility = "NEXT")
    private WebElement NEXT;

    @AndroidFindBy(accessibility = "DONE")
    private WebElement FINISH;

   

    public WebElement getStartedButton() {
        return getStartedButton;
    }

    public void setstarted() {
        getStartedButton.click();
    }

    public WebElement getallow() {
        return locationAccess;
    }

    public void setEntername() {
        edittext.click();
    }

    public void setNumber(String number) {
        enternumber.sendKeys(number);
    }

    public void setremains() {
        remains.click();
    }

    public void Setremains2() {
        remains2.click();
    }

    public void SetNext() {
        NEXT.click();
    }

    public void SetFinish() {
        FINISH.click();
    }
}

