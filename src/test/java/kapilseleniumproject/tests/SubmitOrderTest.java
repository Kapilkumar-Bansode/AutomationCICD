package kapilseleniumproject.tests;

import kapilseleniumproject.TestComponents.BaseTest;
import kapilseleniumproject.pageobject.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest extends BaseTest {
    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData", groups = {"Purchase"})
    public void submitOrder(HashMap<String, String> input) throws IOException {

        ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.addProductToCart(input.get("product"));
        CartPage cartPage = productCatalogue.goToCartPage();

        Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry("India");
        ConfirmationPage confirmationPage = checkoutPage.submitOrder();
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertEquals(confirmMessage.trim(), "THANKYOU FOR THE ORDER.");


    }

    @Test(dependsOnMethods = {"submitOrder"})
    public void OrderHistoryTest() {
        ProductCatalogue productCatalogue = landingPage.loginApplication("kapil.bansode98@gmail.com", "Selenium@1998");
        OrderPage orderPage = productCatalogue.goToOrdersPage();
        Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
    }


    @DataProvider
    public Object[][] getData() throws IOException {
        HashMap<String, String> map = new HashMap<String, String>();
        List<HashMap<String, String>> data = getJsonDataToMap("/Users/kapilkumarbansode/IdeaProjects/SeleniumFrameworkStructure/src/test/java/kapilseleniumproject/data/PurchaseOrder.json");

        return new Object[][]{{data.get(0)}, {data.get(1)}};
    }
}
