import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class eCommerce_tc3 extends BaseTest {

    @Test
    public void totalPriceValidationInCart() throws InterruptedException {

        // fill form test case
        Thread.sleep(7000);
        driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"Aruba\"));"
        ));
        driver.findElement(By.xpath("//*[@text='Aruba']")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mokadem"); // Comment this line to verify toast msg
        driver.findElement(By.id("com.androidsample.generalstore:id/radioMale")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
        Thread.sleep(1000);
        // Add first two products to cart
        driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
        driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
        // wait for page to load "page title"
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
        int cartCount =driver.findElements(By.id("com.androidsample.generalstore:id/productPrice")).size();
        double totalPrice =0;
        for (int i = 0; i<cartCount; i++) {
            String price = driver.findElements(By.id("com.androidsample.generalstore:id/productPrice")).get(i).getText();
            double priceNum= Double.parseDouble(price.substring(1));
            totalPrice += priceNum;
        }
        System.out.println("Total price is "+totalPrice);
        double actualPrice = Double.parseDouble(driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText().substring(1));
        Assert.assertEquals(actualPrice, totalPrice);
        WebElement termsAndCond = driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
        longPress(termsAndCond);
        String alertText = driver.findElement(By.id("com.androidsample.generalstore:id/alertTitle")).getText();
        Assert.assertEquals(alertText, "Terms Of Conditions");
        driver.findElement(By.id("android:id/button1")).click();
        driver.findElement(AppiumBy.className("android.widget.CheckBox")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();
        Thread.sleep(6000);
        Set<String> contexts = driver.getContextHandles();
        for (String context : contexts) {  // to get the avaliable contexts name
            System.out.println(context);
        }
        driver.context("WEBVIEW_com.androidsample.generalstore");
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.name("q"))));
        driver.findElement(By.name("q")).sendKeys("Egypt");
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        driver.context("NATIVE_APP");


    }
}
