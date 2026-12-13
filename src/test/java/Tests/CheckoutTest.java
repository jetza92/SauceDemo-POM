package Tests;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class CheckoutTest extends BaseTest {

    String firstName, lastName, postalCode;

    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        yourCartPage = new YourCartPage();
        checkoutYourInformationPage = new CheckoutYourInformationPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        checkoutCompletePage = new CheckoutCompletePage();

        firstName = "John";
        lastName = "Doe";
        postalCode = "11000";

        validLogIn();
        productsPage.clickAddToCart();
        productsPage.clickCart();
    }

    @Test(priority = 1)
    public void userCanCheckout() {

        yourCartPage.clickCheckoutButton();
        checkoutYourInformationPage.inputFirstName(firstName);
        checkoutYourInformationPage.inputLastName(lastName);
        checkoutYourInformationPage.inputPostalCode(postalCode);
        checkoutYourInformationPage.clickContinueButton();

        Assert.assertEquals(checkoutOverviewPage.getPageTitle(), "Checkout: Overview");
        Assert.assertEquals(checkoutOverviewPage.getProductName(), "Sauce Labs Backpack");

        checkoutOverviewPage.clickFinishButton();

        Assert.assertEquals(checkoutCompletePage.getPageTitle(), "Checkout: Complete!");
        Assert.assertEquals(checkoutCompletePage.getConfirmationMessage(), "Thank you for your order!");

        checkoutCompletePage.clickBackHome();

        Assert.assertEquals(productsPage.getPageTitle(), "Products");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
