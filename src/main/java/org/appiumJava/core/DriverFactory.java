package org.appiumJava.core;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    public static AppiumDriver getDriver() {
        return DRIVER.get();
    }

    public static void initDriver(String platform) {
        try {
            ConfigManager.loadConfig(platform);

            AppiumDriver driver;
            String serverUrl = AppiumServiceManager.getServerUrl().toString();

            if (platform.equalsIgnoreCase("android")) {

                UiAutomator2Options options = new UiAutomator2Options();

                options.setPlatformName("Android");
                options.setAutomationName(ConfigManager.getPlatform("automationName"));
                options.setDeviceName(ConfigManager.getPlatform("deviceName"));

                // App
                String appPath = ConfigManager.getPlatform("appPath");
                String absoluteAppPath = new File(appPath).getAbsolutePath();
                options.setApp(absoluteAppPath);


                // App details
                options.setAppPackage(ConfigManager.getPlatform("appPackage"));
                options.setAppActivity(ConfigManager.getPlatform("appActivity"));

                // Emulator
                options.setAvd(ConfigManager.getPlatform("avdName"));

                // Reset flags
                options.setNoReset(ConfigManager.getPlatformBoolean("noReset"));
                options.setFullReset(ConfigManager.getPlatformBoolean("fullReset"));

                driver = new AndroidDriver(new URL(serverUrl), options);

            } else {

                XCUITestOptions options = new XCUITestOptions();

                options.setPlatformName("iOS");
                options.setAutomationName(ConfigManager.getPlatform("automationName"));
                options.setDeviceName(ConfigManager.getPlatform("deviceName"));
                options.setPlatformVersion(ConfigManager.getPlatform("platformVersion"));

                options.setApp(ConfigManager.getPlatform("appPath"));

                options.setNoReset(ConfigManager.getPlatformBoolean("noReset"));
                options.setCapability("appium:showXcodeLog",
                        ConfigManager.getPlatformBoolean("showXcodeLog"));

                driver = new IOSDriver(new URL(serverUrl), options);
            }

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                    Integer.parseInt(ConfigManager.getCommon("implicitWait"))
            ));

            DRIVER.set(driver);

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to initialize driver for platform: " + platform, e);
        }
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
