package kapilseleniumproject.pageobject;

import kapilseleniumproject.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends AbstractComponent {
    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "a[class*='ng-star-inserted']")
    WebElement submit;
    @FindBy(css = "input[placeholder='Select Country']")
    WebElement country;
    @FindBy(xpath = "(//span[@class='ng-star-inserted'])[2]")
    WebElement SelectCountry;
    By results = By.cssSelector(".ta-results");

    public void selectCountry(String countryName) {
        Actions a = new Actions(driver);
        a.sendKeys(country, countryName).build().perform();
        waitForElementToAppear(results);
        SelectCountry.click();
    }

    public ConfirmationPage submitOrder() {

        submit.click();
        return new ConfirmationPage(driver);
    }

}
