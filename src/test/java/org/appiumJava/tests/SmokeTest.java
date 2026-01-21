package org.appiumJava.tests;

import org.appiumJava.base.BaseTest;
import org.appiumJava.listeners.RetryAnalyzer;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void launchAppTest() {
        System.out.println("Platform: " + driver().getCapabilities().getCapability("platformName"));
        System.out.println("Device: " + driver().getCapabilities().getCapability("deviceName"));
        System.out.println("Automation: " + driver().getCapabilities().getCapability("automationName"));
    }
}
