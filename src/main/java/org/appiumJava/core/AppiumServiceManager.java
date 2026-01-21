package org.appiumJava.core;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.net.URL;

public class AppiumServiceManager {

    private static AppiumDriverLocalService service;

    public static void startServer() {
        if (service == null || !service.isRunning()) {

            AppiumServiceBuilder builder = new AppiumServiceBuilder()
                    .usingAnyFreePort()
                    .withIPAddress("127.0.0.1");

            service = AppiumDriverLocalService.buildService(builder);
            service.start();

            System.out.println("✅ Appium Server started at: " + getServerUrl());
        }
    }

    public static URL getServerUrl() {
        if (service == null) {
            throw new RuntimeException("❌ Appium server is not started yet!");
        }
        return service.getUrl();
    }

    public static void stopServer() {
        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("🛑 Appium Server stopped.");
        }
    }
}
