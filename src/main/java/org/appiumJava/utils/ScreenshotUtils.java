package org.appiumJava.utils;

import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class ScreenshotUtils {

    public static String takeScreenshot(AppiumDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String folderPath = "target/screenshots";
            new File(folderPath).mkdirs();

            String filePath = folderPath + "/" + testName + "_" + System.currentTimeMillis() + ".png";
            FileUtils.copyFile(src, new File(filePath));

            return filePath;

        } catch (Exception e) {
            System.out.println("❌ Screenshot capture failed: " + e.getMessage());
            return null;
        }
    }
}
