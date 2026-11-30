# EcommerceMobileHub Android and iOS

EcommerceMobileHub Android and iOS is a Java, Maven, Appium, Selenium, and TestNG automation framework for the General-Store ecommerce demo application. It contains separate Android and iOS page-object and base-class implementations.

## Test Coverage

### Android

- Launching the application and validating the home page
- Entering a customer name
- Selecting a country
- Validating toast messages
- Browsing products
- Adding a product to the cart
- Reading terms and conditions
- Completing purchase-related flows

### iOS

- Launching the application
- Validating the home-page name field

The iOS test section is currently commented out in `testng.xml` and requires an iOS `.app` or `.ipa` build.

## Project Structure

```text
EcommerceMobileHubAndroidAndiOS/
├── pom.xml
├── testng.xml
├── resources/
│   └── General-Store.apk
└── src/test/java/
    ├── pageObjectsAndroid/       # Android page objects
    ├── pageObjectsiOS/           # iOS page objects
    ├── testBaseAndroid/          # Android Appium setup and teardown
    ├── testBaseiOS/              # iOS Appium setup and teardown
    ├── testCasesAndroid/         # Android TestNG tests
    └── testCasesiOS/             # iOS TestNG tests
```

## Technologies

- Java
- Maven
- Appium Java Client 10.0.0
- Selenium Java 4.35.0
- TestNG 7.11.0
- Android UiAutomator2
- iOS XCUITest

## Prerequisites

### General

Install and configure:

1. JDK
2. Maven
3. Node.js
4. Appium
5. Android Studio and Android SDK for Android testing
6. Xcode, Xcode Command Line Tools, and iOS simulators for iOS testing

Start the Appium server on the default URL:

```bash
appium
```

The configured server URL is:

```text
http://127.0.0.1:4723
```

Install the required Appium drivers:

```bash
appium driver install uiautomator2
appium driver install xcuitest
```

## Android Setup

Start one or more Android emulators, then verify them:

```bash
adb devices
```

The current `testng.xml` runs Android tests on two Android Virtual Devices:

| Suite test | Device name | Appium system port |
|---|---|---|
| GoogleDevice1Test | `Medium Phone API 36` | `8200` |
| GoogleDevice2Test | `Pixel 6 API 36` | `8201` |

Update `testng.xml` if the emulator names or Appium system ports differ on your machine.

### Android Application Configuration

`testBaseAndroid/BaseClass.java` currently contains a Windows-style absolute APK path:

```text
C:\Workspaces\April2025BatchTest\MobleV2\resources\General-Store.apk
```

Update it to the local project APK location before running Android tests. A portable macOS configuration is:

```java
options.setApp(System.getProperty("user.dir") + "/resources/General-Store.apk");
```

## iOS Setup

Update `testBaseiOS/BaseClass.java` with the iOS simulator/device details and application location:

- `setDeviceName(...)`
- `setPlatformVersion(...)`
- `setApp(...)`, or `setBundleId(...)` for an installed app
- `setUdid(...)` when using a physical device

After configuring iOS, uncomment the iOS test block in `testng.xml`:

```xml
<test name="iOSDevice1Test">
  <parameter name="deviceName" value="simulator-5554"/>
  <classes>
    <class name="testCasesiOS.LaunchApp"/>
  </classes>
</test>
```

For a simulator, make sure the simulator is running and that XCUITest can launch the configured `.app` build.

## Running the Tests

From the project directory:

```bash
cd /Users/nirmala/Workspaces/Oct2026Batch/EcommerceMobileHubAndroidAndiOS
mvn clean test
```

Run the suite explicitly with the TestNG configuration:

```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

Run individual Android test classes by using your IDE's TestNG runner or Maven test filtering, for example:

```bash
mvn test -Dtest=testCasesAndroid.LaunchApp
```

## Reports and Artifacts

Test executions may generate:

- `target/` - compiled classes and Maven reports
- `test-output/` - TestNG reports
- Screenshots or videos - if added to test configuration
- Appium server logs - if configured from the server command

## Notes

- Appium Server must be running before test execution.
- Android and iOS device names must match the names visible to Appium.
- Two Android tests require two available emulators and enough resources for parallel execution.
- Update hard-coded application paths before moving the project to another machine.
- Keep the Android APK and iOS application build compatible with the configured devices and platform versions.
