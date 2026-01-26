import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class eCommerce_tc2 extends BaseTest {

    @Test
    public void addProductToCart() throws InterruptedException {

        // fill form test case
        Thread.sleep(7000);
        driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"Egypt\"));"
        ));
        driver.findElement(By.xpath("//*[@text='Egypt']")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mokadem"); // Comment this line to verify toast msg
        driver.findElement(By.id("com.androidsample.generalstore:id/radioMale")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
        Thread.sleep(1000);
//        String toastMsg = driver.findElement(By.xpath("//android.widget.Toast")).getAttribute("name"); // Toast msgs
//        Assert.assertEquals(toastMsg, "Please enter your name");
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"Jordan 6 Rings\"));"
        ));
        // logic for getting list of product and click add to cart
        int itemCount = driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).size();
        for (int i =0 ; i<itemCount ; i++){
            String itemName = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
            if(itemName.equalsIgnoreCase("Jordan 6 Rings")){
                driver.findElements(By.xpath("(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"])")).get(i).click();
            }
        }
        driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
        // wait for page to load "page title"
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
        String productName = driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
        String productPrice = driver.findElement(By.id("com.androidsample.generalstore:id/productPrice")).getText();
        Assert.assertEquals(productName, "Jordan 6 Rings");
        Assert.assertEquals(productPrice, "$165.0");
    }
}
