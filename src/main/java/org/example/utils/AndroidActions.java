package org.example.utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import static io.appium.java_client.CommandExecutionHelper.executeScript;

public class AndroidActions {

    AndroidDriver driver;
    waitUtils waitUtils ;
    public AndroidActions(AndroidDriver driver) {
        this.driver = driver;
        this.waitUtils= new waitUtils(driver);
    }


    // -------------------------- Actions --------------------------------------------
    public void click(By locator) {
        waitUtils.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        element.click();
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }

        );
    }
    public void type(By locator, String text) {
        waitUtils.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        element.clear();
                        element.sendKeys(text);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
    }

    public String getText(By locator) {
        return waitUtils.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        String msg = element.getText();
                        return !msg.isEmpty() ? msg : null;
                    }catch (Exception e) {
                        return null;
                    }
                }
        );
    }
    public void longPress(WebElement element) {
         waitUtils.fluentWait().until(d ->
                {
                    try {
                        ((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
                                "elementId", ((RemoteWebElement) element).getId(),
                                "duration", 2000
                        ));
                        return true;
                    }catch (Exception e) {
                        return null;
                    }
                });
    }

    public void longPress(By locator) {
        waitUtils.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        ((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
                                "elementId", ((RemoteWebElement) element).getId(),
                                "duration", 2000
                        ));
                        return true;
                    }catch (Exception e) {
                        return null;
                    }
                });
    }
    public void swipeGesture(WebElement element, String direction) {
        //JavaScript Executor swipe gesture
        driver.executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", direction,
                "percent", 0.15
        ));

    }
    public void scrollToText(String text) {
                    waitUtils.fluentWait().until(d -> {
                        for (int attempt = 1; attempt <= 2; attempt++) {
                            try {
                                // Always reset to top before new attempt
                                d.findElement(AppiumBy.androidUIAutomator(
                                        "new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(10)"
                                ));
                                // Now try to scroll into view
                                d.findElement(AppiumBy.androidUIAutomator(
                                        "new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));"
                                ));
                                return true;
                            } catch (Exception e) {
                                // ignore and retry
                            }
                        }
                        return false;
                    });
                }}

