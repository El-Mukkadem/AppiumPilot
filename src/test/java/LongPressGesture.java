import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LongPressGesture extends BaseTest {

    @Test
    public void LongPressGestureTest() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"1. Custom Adapter\"]")).click();
        //long press on an element using Java ScriptExecutor
        WebElement longPressElement = driver.findElement(
                By.xpath("//android.widget.TextView[@text=\"People Names\"]"));
        longPress(longPressElement);
        // -------------------------------------------------------
        // Long press using TouchAction
//        longPress(longPressElement);

        // Assert the context menu is displayed
        boolean isContextMenuDisplayed = driver.findElement(By.id("android:id/title")).isDisplayed();
        Assert.assertTrue(isContextMenuDisplayed);


        Thread.sleep(3000);

    }
}
