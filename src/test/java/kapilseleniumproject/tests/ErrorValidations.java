package kapilseleniumproject.tests;

import com.aventstack.extentreports.ExtentReports;

import kapilseleniumproject.TestComponents.BaseTest;
import kapilseleniumproject.TestComponents.Retry;
import kapilseleniumproject.pageobject.CartPage;

import kapilseleniumproject.pageobject.ProductCatalogue;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidations extends BaseTest {

    ExtentReports extent;

    @Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)


    public void LoginErrorValidation() throws IOException {

        ProductCatalogue productCatalogue = landingPage.loginApplication("kapil.bansode98@gmail.com", "Relenium@1998");
        Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

    }

    @Test
    public void ProductErrorValidation() {

        String productName = "ZARA COAT 3";
        ProductCatalogue productCatalogue = landingPage.loginApplication("kapil.bansode98@gmail.com", "Selenium@1998");
        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.addProductToCart(productName);
        CartPage cartPage = productCatalogue.goToCartPage();

        Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
        Assert.assertFalse(match);
    }
}
