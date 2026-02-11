import org.example.android.CartPage;
import org.example.android.FormPage;
import org.example.android.ProductsPage;
import org.example.utils.JsonReader;
import org.example.utils.PropertyReader;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

import static org.example.utils.PropertyReader.getProperty;

public class CartPageTest extends BaseTest {
    JsonReader jsonReader;

    @Test
    public void testCartPageTermsAndConditions() throws MalformedURLException, InterruptedException {
        PropertyReader.loadProperties();
        new FormPage(driver)
                .setCountry(getProperty("countryName"))
                .setName(getProperty("name"))
                .selectMaleGender()
                .clickShopButton();
        new ProductsPage(driver)
                .addItemToCartByName(getProperty("itemName"))
                .goToCart();
        new CartPage(driver)
                .longPressTermsAndConditions()
                .closeAlert()
                .acceptTermsAndConditions()
                .proceedToCheckout();
        Thread.sleep(2000);
    }
    @Test
    public void testCartPageTermsAndConditions2() throws MalformedURLException, InterruptedException {
        new FormPage(driver)
                .setCountry(testData.getJsonData("countryName"))
                .setName(testData.getJsonData("name"))
                .selectMaleGender()
                .clickShopButton();
        new ProductsPage(driver)
                .addItemToCartByName(testData.getJsonData("itemName"))
                .goToCart();
        new CartPage(driver)
                .longPressTermsAndConditions()
                .closeAlert()
                .acceptTermsAndConditions()
                .proceedToCheckout();
        Thread.sleep(2000);
    }






    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("data");
    }
}
