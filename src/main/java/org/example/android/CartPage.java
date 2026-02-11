package org.example.android;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.example.utils.AndroidActions;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class CartPage extends AndroidActions {
    AndroidDriver driver;

    public CartPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
    }
    //--------------------Page Locators------------------------
    final private By termsButton = By.id("com.androidsample.generalstore:id/termsButton");
    final private By alertTitle = By.id("com.androidsample.generalstore:id/alertTitle");
    final private By closeButton = By.id("android:id/button1");
    final private By checkBox = AppiumBy.className("android.widget.CheckBox");
    final private By proceedButton = By.id("com.androidsample.generalstore:id/btnProceed");

    //--------------------Page Actions--------------------------
    public CartPage longPressTermsAndConditions() {
        longPress(termsButton);
        return this;
    }
    public String getAlertTitleText() {
        return getText(alertTitle);
    }
    public CartPage closeAlert() {
        click(closeButton);
        return this;
    }
    public CartPage acceptTermsAndConditions() {
        click(checkBox);
        return this;}
    public  CartPage proceedToCheckout() {
        click(proceedButton);
        return this;
    }




}
