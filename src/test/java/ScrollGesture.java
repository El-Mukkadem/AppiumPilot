import io.appium.java_client.AppiumBy;
import org.testng.annotations.Test;

public class ScrollGesture extends BaseTest {

    @Test
    public void scrollDemoTest() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
       //Using google engine scrollable to scroll to an element with text "WebView"
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"
        ));


        Thread.sleep(3000);

    }
}
