package pageObjectsiOS;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomePage extends BasePage {

    // constructor
    public HomePage(IOSDriver driver) {
        super(driver);
    }

    // ===== locators (imaginary iOS IDs matching your Android UX) =====
    @iOSXCUITFindBy(accessibility = "nameField")
    WebElement nameField;

    @iOSXCUITFindBy(accessibility = "btnLetsShop")
    WebElement letsShopBtn;

    @iOSXCUITFindBy(accessibility = "countryPicker")
    WebElement countryDropdown;

    // If you surface a toast-style banner on iOS, expose it via accessibility
    @iOSXCUITFindBy(accessibility = "toastMessage")
    WebElement toastMsg;

    // ===== actions =====

    // On iOS, text fields often expose current text via the "value" attribute.
    public String verifyHomePage() {
        return nameField.getAttribute("value"); // e.g., placeholder or entered text
    }

    public void enterName() {
        nameField.clear();
        nameField.sendKeys("Sid");
    }

    public void clickLetsShop() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(letsShopBtn));
        letsShopBtn.click();
    }

    public void clickCountryDropdown() {
        countryDropdown.click();
    }

    public String getToastMsg() {
        // iOS commonly uses "label" or "name" for visible text on static elements
        String label = toastMsg.getAttribute("label");
        return (label != null && !label.isEmpty()) ? label : toastMsg.getAttribute("name");
    }
}
