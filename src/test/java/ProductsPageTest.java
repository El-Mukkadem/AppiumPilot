import org.example.android.FormPage;
import org.example.android.ProductsPage;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class ProductsPageTest extends BaseTest {


    @Test
    public void testProductsPage() throws MalformedURLException, InterruptedException {
        new FormPage(driver)
                .setCountry("Aruba")
                .setName("Mokadem")
                .selectMaleGender()
                .clickShopButton();
        new ProductsPage(driver)
                .addItemToCartByName("Jordan 6 Rings")
                .goToCart();
        Thread.sleep(2000);
    }
    @Test
    public void testProductsPageByIndex() throws MalformedURLException, InterruptedException {
        new FormPage(driver)
                .setCountry("Aruba")
                .setName("Mokadem")
                .selectMaleGender()
                .clickShopButton();
        new ProductsPage(driver)
                .addItemToCartByIndex(0)
                .addItemToCartByIndex(1)
                .goToCart();
        Thread.sleep(2000);
    }
}
