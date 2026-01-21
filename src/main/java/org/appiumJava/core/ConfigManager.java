package org.appiumJava.core;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Properties COMMON_PROPS = new Properties();
    private static final Properties PLATFORM_PROPS = new Properties();

    public static void loadConfig(String platform) {
        try {
            // Load common.properties from classpath
            try (InputStream commonStream = ConfigManager.class.getClassLoader()
                    .getResourceAsStream("configs/common.properties")) {

                if (commonStream == null) {
                    throw new RuntimeException("❌ configs/common.properties not found in src/test/resources");
                }
                COMMON_PROPS.load(commonStream);
            }

            // Load platform specific config
            String platformFile = platform.equalsIgnoreCase("ios")
                    ? "configs/ios.properties"
                    : "configs/android.properties";

            try (InputStream platformStream = ConfigManager.class.getClassLoader()
                    .getResourceAsStream(platformFile)) {

                if (platformStream == null) {
                    throw new RuntimeException("❌ " + platformFile + " not found in src/test/resources");
                }
                PLATFORM_PROPS.load(platformStream);
            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load config files for platform: " + platform, e);
        }
    }

    public static String getCommon(String key) {
        return COMMON_PROPS.getProperty(key);
    }

    public static String getPlatform(String key) {
        return PLATFORM_PROPS.getProperty(key);
    }

    public static boolean getPlatformBoolean(String key) {
        return Boolean.parseBoolean(getPlatform(key));
    }
}
