package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.ProductsPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class AddToCartTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();

        validLogIn();
    }

    @Test(priority = 1)
    public void verifyAddToCartFunctionality() {

        productsPage.clickAddToCart();

        Assert.assertTrue(productsPage.removeButton.isDisplayed());
        Assert.assertEquals(productsPage.getCartBadge(), "1");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
