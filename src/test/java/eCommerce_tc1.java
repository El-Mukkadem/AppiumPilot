import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class eCommerce_tc1 extends BaseTest {

    @Test
    public void fillForm() throws InterruptedException {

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

    }
}
