# Appium Automation Framework (Android + iOS) | Java + TestNG + Maven

A clean **cross-platform Appium automation framework skeleton** built using **Java + TestNG + Maven**, supporting both **Android** and **iOS** execution using a single codebase. Has **Extent reports** for test execution reporting.

This framework is designed to be:
- **Scalable** (POM structure + reusable utils)
- **CI/CD friendly** (Maven driven execution)
- **Cross-platform** (Android + iOS with the same tests/pages)
- **Maintainable** (clean separation of concerns)

---

## 🚀 Tech Stack

- **Language:** Java (JDK 21)
- **Build Tool:** Maven
- **Test Runner:** TestNG
- **Mobile Automation:** Appium (Appium 2)
- **Android Driver:** UiAutomator2
- **iOS Driver:** XCUITest
- **Reporting:** Extent Reports
- **Logging:** Console logging (LogUtils)

---

## ✅ Key Features

### 🔥 Cross Platform Support
- Runs tests on **Android** and **iOS**
- Uses a **single testng.xml**
- Platform is controlled via Maven profile (`-Pandroid` / `-Pios`)

### ⚙️ Appium Server Auto Start/Stop
Appium server is started and stopped automatically using:
- `AppiumDriverLocalService`

No need to manually run Appium in a separate terminal.

### 🧩 Reusable Utilities
- `WaitUtils` → explicit waits
- `GestureUtils` → swipe up/down/left/right using W3C Actions
- `ScreenshotUtils` → screenshot on failure
- `LogUtils` → readable logs

### 🧪 TestNG Listener Support
- Logs test execution
- Captures screenshot on failure
- Easy extension for Extent Reports / Allure later

---

## 🛠 Prerequisites (Mac Setup)

### ✅ Install Java
```bash
java -version
```

Recommended: **JDK 21**

---

### ✅ Install Maven
```bash
mvn -version
```

---

### ✅ Install Node + Appium
```bash
node -v
npm -v
appium -v
```

Install Appium (Appium 2):
```bash
npm install -g appium@2.19.0
```

---

### ✅ Install Appium Drivers
```bash
appium driver list --installed
```

Install required drivers:
```bash
appium driver install xcuitest
appium driver install uiautomator2
```

---

### ✅ Android Setup
- Install Android Studio
- Set `ANDROID_HOME`
- Ensure `adb` is available

Verify:
```bash
adb devices
```

---

### ✅ iOS Setup
- Install Xcode
- Install Xcode Command Line Tools

Verify:
```bash
xcode-select -p
xcrun simctl list devices
```

---

## 📲 Apps Under Test

Place your app builds here:

```
src/test/resources/apps/
```

Example:
- Android: `*.apk`
- iOS Simulator: `*.app`

---

## ⚙️ Configuration Files

### `common.properties`
Used for common values like server URL / timeouts (if required).

### `android.properties`
Android specific config example:

```properties
platformName=Android
deviceName=Pixel_9_Pro_API_36
automationName=UiAutomator2
appPath=src/test/resources/apps/android_app.apk
appPackage=com.saucelabs.mydemoapp.rn
appActivity=com.saucelabs.mydemoapp.rn.MainActivity
```

### `ios.properties`
iOS specific config example:

```properties
platformName=iOS
deviceName=iPhone 15
automationName=XCUITest
platformVersion=17.0
appPath=src/test/resources/apps/ios_app.app
```

---

## ▶️ How to Run Tests

### ✅ Run Android Tests
```bash
mvn clean test -Pandroid
```

### ✅ Run iOS Tests
```bash
mvn clean test -Pios
```

### ✅ Run with default platform (android)
```bash
mvn clean test
```

---

## 🧪 TestNG Execution

Single `testng.xml` is used for execution:

```xml
<parameter name="platform" value="${platform}"/>
```

The Maven profile sets the platform property automatically.

---

## 📸 Screenshots on Failure

On any test failure, screenshot is captured automatically:

```
target/screenshots/
```

Example:
```
target/screenshots/launchAppTest_1700000000000.png
```

---

## 📊 Reports

If Extent Reports is enabled, output will be generated at:

```
target/extent-report.html
```

---

## 🧠 Best Practices Followed

- Single responsibility for each layer:
    - `DriverFactory` → Driver init/quit
    - `AppiumServiceManager` → Appium lifecycle
    - `Utils` → reusable test actions
    - `BasePage` → common POM base methods
- W3C capability compliant structure
- Maven profile driven execution for CI/CD

---

## 🧩 Future Enhancements (Planned)

- Parallel execution using TestNG + ThreadLocal
- Allure reporting integration
- GitHub Actions CI pipeline
- Cloud execution support (BrowserStack / SauceLabs)
- Better logging using Log4j2 / SLF4J
- Data-driven execution via JSON/Excel

---

## 👤 Author

**Sidharth Khurana**  
