package Tests;

import Base.BaseTest;
import Base.ExcelReader;
import Pages.LoginPage;
import Pages.ProductsPage;
import Pages.YourCartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class RemoveFromCartTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");
        excelReader = new ExcelReader("src/main/resources/LoginTestData.xlsx");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        yourCartPage = new YourCartPage();

        validLogIn();
    }

    @Test(priority = 1)
    public void userCanRemoveProductFromProductsPage() {

        productsPage.clickAddToCart();
        Assert.assertTrue(productsPage.removeButton.isDisplayed());
        Assert.assertEquals(productsPage.getCartBadge(), "1");

        productsPage.clickRemove();

        Assert.assertTrue(productsPage.addToCartButton.isDisplayed());
    }

    @Test(priority = 2)
    public void userCanRemoveProductFromYourCartPage() {

        productsPage.clickAddToCart();
        productsPage.clickCart();
        Assert.assertEquals(yourCartPage.getPageTitle(), "Your Cart");

        yourCartPage.clickRemoveButton();

        Assert.assertTrue(yourCartPage.driver.findElements(By.id("remove-sauce-labs-backpack")).isEmpty());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
