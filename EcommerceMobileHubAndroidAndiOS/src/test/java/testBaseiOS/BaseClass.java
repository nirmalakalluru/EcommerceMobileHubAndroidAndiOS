package testBaseiOS;

import java.net.URI;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

public class BaseClass {
    public IOSDriver driver;

    @BeforeClass
    public void ConfigureAppium() throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 15 Pro")        // Simulator or device name
                .setPlatformVersion("17.2")            // Match your sim/device
                .setAutoAcceptAlerts(true)
                // Point this to your .app (simulator) or .ipa (real device)
                .setApp("/Users/nirmala/Workspaces/Oct2026Batch/AppiumV01/src/test/java/resources/General-Store.apk");
        

        // If running on a real device, you may also need:
        // options.setUdid("YOUR_DEVICE_UDID");
        // options.setBundleId("com.example.GeneralStore"); // if launching installed app
        // options.setXcodeSigningId("Apple Development");
        // options.setUpdatedWDABundleId("com.yourteam.WebDriverAgentRunner");

        driver = new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
