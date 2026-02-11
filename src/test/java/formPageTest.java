import org.example.android.FormPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class formPageTest extends BaseTest{

    @Test
    public void selectMaleGenderTest() throws MalformedURLException, InterruptedException {
        new FormPage(driver)
                .validateFormPage()
                .setCountry("Aruba")
                .setName("Mokadem")
                .selectMaleGender()
                .clickShopButton()
                ;
                Thread.sleep(4000);

    }

}

