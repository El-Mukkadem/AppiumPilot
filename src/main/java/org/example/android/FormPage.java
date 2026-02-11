package org.example.android;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.example.utils.AndroidActions;
import org.example.utils.waitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class FormPage extends AndroidActions {
    AndroidDriver driver;
    waitUtils waitUtils ;


    public FormPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        this.waitUtils= new waitUtils(driver);
    }

    private final By countryArrow = By.id("com.androidsample.generalstore:id/spinnerCountry");
    private final By countryName = By.xpath("//*[@text='Aruba']");
    private final By nameField = By.id("com.androidsample.generalstore:id/nameField");
    private final By maleRadioBtn = By.id("com.androidsample.generalstore:id/radioMale");
    private final By femaleRadioBtn = By.id("com.androidsample.generalstore:id/radioFemale");
    private final By shopButton = By.id("com.androidsample.generalstore:id/btnLetsShop");
    private final By pageTitle2 = By.id("com.androidsample.generalstore:id/toolbar_title");

    public FormPage setCountry(String country) {
        click(countryArrow);
        scrollToText(country);
        click(countryName);
        return this;
    }

    public FormPage setName(String name) {
        type(nameField, name);
        return this;
    }

    public FormPage selectMaleGender() {
        click(maleRadioBtn);
        return this;
    }

    public FormPage clickShopButton() {
        click(shopButton);
        return this;
    }

    public FormPage selectFemaleGender() {
        click(femaleRadioBtn);
        return this;
    }

    public FormPage validateFormPage() {
        waitUtils.fluentWait().until(d ->
        {
            try {
                String pageTitle = driver.findElement(pageTitle2).getText();
                new SoftAssert().assertEquals(pageTitle, "General Store");
                return true;
            }catch (Exception e) {
                return null;
            }

        });
    return this;}

}
