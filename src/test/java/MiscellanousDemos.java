import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.testng.annotations.Test;

public class MiscellanousDemos extends BaseTest{

    @Test
    public void Miscellanous() throws InterruptedException {

        driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Preference\"]")).click();
        driver.findElement(AppiumBy.accessibilityId("3. Preference dependencies")).click();
        driver.findElement(By.xpath("//android.widget.CheckBox[@resource-id=\"android:id/checkbox\"]")).click();
        DeviceRotation landscape = new DeviceRotation(0,0,90); //rotate
        driver.rotate(landscape);
        driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
        driver.findElement(By.id("android:id/edit")).sendKeys("helloWifi");
        driver.findElement(By.id("android:id/button1")).click();
        driver.pressKey(new KeyEvent(AndroidKey.HOME)); //Key Events like HOME - Enter - Back


        Thread.sleep(3000);

    }
}
