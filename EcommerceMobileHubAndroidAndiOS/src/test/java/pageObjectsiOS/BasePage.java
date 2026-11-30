package pageObjectsiOS;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class BasePage {

    // constructor
    IOSDriver driver;
    // This is the constructor for the BasePage class.
    // It takes an IOSDriver object as an argument, which is used to interact
    // with the iOS app.

    public BasePage(IOSDriver driver) {
        this.driver = driver; // The passed driver is assigned to the instance variable driver. This allows
        // the class and its subclasses to use it for app interactions.
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);

        // PageFactory.initElements(driver, this);
        // The above line initializes the elements defined in the class using
        // Appium's PageFactory with mobile-aware decorators.
    }

    // ======================
    // locators (add in child pages)
    // ======================

    // ======================
    // action / utility methods
    // ======================

    /**
     * Generic "scroll until text is visible" for iOS.
     * Strategy:
     *  1) Try to locate the element by Class Chain (label/name/value).
     *  2) If not found, perform a swipe up and retry (limited attempts).
     */
    public void scrollToText(String text) {
        String classChain = "**/XCUIElementTypeStaticText[`label == '" + text + "' OR name == '" + text + "' OR value == '" + text + "'`]";
        int attempts = 0;
        while (attempts < 7 && !isElementPresent(AppiumBy.iOSClassChain(classChain))) {
            swipeUp();
            attempts++;
        }
        // After attempts, element may or may not be on screen; callers can verify/pick next step.
    }

    /**
     * Scroll until the text is visible, then tap it.
     */
    public void scrollToTextAndClick(String text) {
        String classChain = "**/XCUIElementTypeStaticText[`label == '" + text + "' OR name == '" + text + "' OR value == '" + text + "'`]";
        int attempts = 0;
        List<WebElement> matches = driver.findElements(AppiumBy.iOSClassChain(classChain));

        while (attempts < 7 && matches.isEmpty()) {
            swipeUp();
            attempts++;
            matches = driver.findElements(AppiumBy.iOSClassChain(classChain));
        }

        if (!matches.isEmpty()) {
            matches.get(0).click();
        } else {
            // Optional: throw if critical
            // throw new RuntimeException("Text not found after scrolling: " + text);
        }
    }

    /**
     * Press Back:
     *  - Try standard navigate().back()
     *  - If that doesn’t work, try tapping a typical iOS nav-bar back button.
     */
    public void pressBack() {
        try {
            driver.navigate().back();
        } catch (Exception e) {
            // Fallback: common iOS back button in a UINavigationBar
            List<WebElement> backButtons = driver.findElements(
                AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label == 'Back' OR name == 'Back'`]")
            );
            if (!backButtons.isEmpty()) {
                backButtons.get(0).click();
            }
        }
    }

    /**
     * Switch context (e.g., "NATIVE_APP" or "WEBVIEW_xxx")
     */
    public void switchContext(String context) {
        driver.context(context);
    }

    // ======================
    // private helpers
    // ======================

    private boolean isElementPresent(By by) {
        return !driver.findElements(by).isEmpty();
    }

    /**
     * Simple swipe up using the W3C "mobile: swipe" endpoint (XCUITest driver).
     * Adjust direction/velocity as needed.
     */
    private void swipeUp() {
        Map<String, Object> params = new HashMap<>();
        params.put("direction", "up");
        // Optional: params.put("velocity", 2500);
        driver.executeScript("mobile: swipe", params);
    }
}
