package org.example.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.ArrayList;

public class waitUtils {
    private AndroidDriver driver;

    public waitUtils(AndroidDriver driver) {
        this.driver = driver;
    }

    public FluentWait<AndroidDriver> fluentWait() {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(100))
                .ignoreAll(getException());
    }

    private ArrayList<Class<? extends Exception>> getException () {
        ArrayList<Class<? extends Exception>> exceptions = new ArrayList<>();
        exceptions.add(NullPointerException.class);
        exceptions.add(NoSuchElementException.class);
        exceptions.add(StaleElementReferenceException.class);
        exceptions.add(ElementNotInteractableException.class);
        exceptions.add(ElementClickInterceptedException.class);
        return exceptions;
    }
}
