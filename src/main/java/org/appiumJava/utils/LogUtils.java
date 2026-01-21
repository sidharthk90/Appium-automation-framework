package org.appiumJava.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogUtils {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private LogUtils() {
        // Utility class - prevent object creation
    }

    public static void info(String message) {
        System.out.println("ℹ️  [" + now() + "] " + message);
    }

    public static void pass(String message) {
        System.out.println("✅ [" + now() + "] " + message);
    }

    public static void warn(String message) {
        System.out.println("⚠️  [" + now() + "] " + message);
    }

    public static void error(String message) {
        System.err.println("❌ [" + now() + "] " + message);
    }

    public static void error(String message, Throwable t) {
        System.err.println("❌ [" + now() + "] " + message);
        t.printStackTrace();
    }

    private static String now() {
        return LocalDateTime.now().format(FORMATTER);
    }
}
