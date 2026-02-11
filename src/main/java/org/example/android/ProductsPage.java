package org.example.android;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.example.utils.AndroidActions;
import org.example.utils.waitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage extends AndroidActions {
    AndroidDriver driver;
waitUtils waitUtils;
    public ProductsPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        this.waitUtils= new waitUtils(driver);

    }


    private final By itemName = By.id("com.androidsample.generalstore:id/productName");
    private final By addToCartButton = By.id("com.androidsample.generalstore:id/productAddCart");
    private final By cartButton = By.id("com.androidsample.generalstore:id/appbar_btn_cart");


    public ProductsPage addItemToCartByName(String productName) {
        scrollToText(productName);
        List items = driver.findElements(itemName);
        int itemCount = items.size();
        waitUtils.fluentWait().until(d ->
        {
            try {
                for (int i = 0; i < itemCount; i++) {
                    String itemNames = driver.findElements(itemName).get(i).getText();
                    if (itemNames.equalsIgnoreCase(productName)) {
                        driver.findElements(addToCartButton).get(i).click();
                    }
                }
                return true;
            } catch (Exception e) {
                return false;
            }
        }
    );
        return this;
    }
    public ProductsPage addItemToCartByIndex(int index) {
        waitUtils.fluentWait().until(d ->
                {
                    try {
                        driver.findElements(addToCartButton).get(index).click();
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                });
        return this;
    }
    public ProductsPage goToCart() {
        click(cartButton);
        return this;
    }
}
