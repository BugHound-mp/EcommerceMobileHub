package pageObjects;


import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class BasePage {

    // Android Driver
    protected AndroidDriver driver;

    // Explicit Wait
    protected WebDriverWait wait;

    // Constructor
    public BasePage(AndroidDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    // Generic scroll to text method
    public void scrollToText(String text) {

        String scrollCommand =
                "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                + ".setAsVerticalList()"
                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.androidUIAutomator(scrollCommand)));

        System.out.println("Element found: " + text);
    }

    // Generic scroll and click method
    public void scrollToTextAndClick(String text) {

        String scrollCommand =
                "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                + ".setAsVerticalList()"
                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(scrollCommand)));

        element.click();

        System.out.println("Successfully clicked: " + text);
    }

    // Press Android back button
    public void pressBack() {

        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    // Switch context (NATIVE_APP / WEBVIEW)
    public void switchContext(String context) {

        driver.context(context);
    }
}