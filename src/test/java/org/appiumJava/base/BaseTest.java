package org.appiumJava.base;

import io.appium.java_client.AppiumDriver;
import org.appiumJava.core.AppiumServiceManager;
import org.appiumJava.core.DriverFactory;
import org.testng.annotations.*;

public class BaseTest {

    @Parameters({"platform"})
    @BeforeClass(alwaysRun = true)
    public void setUp(String platform) {

        // Start Appium automatically
        AppiumServiceManager.startServer();

        // Start driver
        DriverFactory.initDriver(platform);
    }

    public AppiumDriver driver() {
        return DriverFactory.getDriver();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();

        // Stop Appium automatically
        AppiumServiceManager.stopServer();
    }
}
