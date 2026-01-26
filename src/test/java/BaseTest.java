import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public class BaseTest {

public AndroidDriver driver;
public AppiumDriverLocalService service;
    @BeforeMethod
    public void ConfigureAppium() throws URISyntaxException, MalformedURLException {
        //intsall appium server
        service = new AppiumServiceBuilder().withAppiumJS(new File("//opt//homebrew//lib//node_modules//appium//build//lib//main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723)
                .build();
        service.start();

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 3a");
        options.setApp("//Users//mahmoudel-mokadem//Downloads//Automation Projects//AppiumPilot//src//test//java//resources//General-Store.apk");
//        options.setApp("//Users//mahmoudel-mokadem//appium//chromedriver-mac-arm64");

        // Option A: Explicit Chromedriver binary (preferred when offline or deterministic)
        // Assumption: you will place matching chromedriver for Chrome 143 at this path on your Mac
        options.setChromedriverExecutable("//Users//mahmoudel-mokadem//appium//chromedriver-mac-arm64 2//chromedriver");
        // Alternative: point to a directory containing multiple chromedrivers
        // options.setCapability("chromedriverExecutableDir", "/Users/mahmoudel-mokadem/appium-chromedrivers");

        // appium code to launch app
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
        service.stop();
    }

    public void longPress(WebElement element) {
        driver.executeScript("mobile: longClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "duration", 2000
        ));


    }
    public void swipeGesture(WebElement element, String direction) {
        //JavaScript Executor swipe gesture
        driver.executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", direction,
                "percent", 0.15
        ));
    }
}
