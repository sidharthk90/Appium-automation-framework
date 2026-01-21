package org.appiumJava.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class GestureUtils {

    private GestureUtils() {
        // Utility class - prevent object creation
    }

    public static void swipeUp(AppiumDriver driver) {
        swipe(driver, Direction.UP, 0.7, 0.3);
    }

    public static void swipeDown(AppiumDriver driver) {
        swipe(driver, Direction.DOWN, 0.3, 0.7);
    }

    public static void swipeLeft(AppiumDriver driver) {
        swipeHorizontal(driver, Direction.LEFT, 0.7, 0.3);
    }

    public static void swipeRight(AppiumDriver driver) {
        swipeHorizontal(driver, Direction.RIGHT, 0.3, 0.7);
    }

    private static void swipe(AppiumDriver driver, Direction direction, double startRatio, double endRatio) {
        Dimension size = driver.manage().window().getSize();

        int centerX = size.width / 2;
        int startY = (int) (size.height * startRatio);
        int endY = (int) (size.height * endRatio);

        performSwipe(driver, centerX, startY, centerX, endY, direction);
    }

    private static void swipeHorizontal(AppiumDriver driver, Direction direction, double startRatio, double endRatio) {
        Dimension size = driver.manage().window().getSize();

        int centerY = size.height / 2;
        int startX = (int) (size.width * startRatio);
        int endX = (int) (size.width * endRatio);

        performSwipe(driver, startX, centerY, endX, centerY, direction);
    }

    private static void performSwipe(AppiumDriver driver, int startX, int startY, int endX, int endY, Direction direction) {

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));

        System.out.println("✅ Swipe performed: " + direction);
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}
