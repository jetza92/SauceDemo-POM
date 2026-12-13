package Tests;

import Base.BaseTest;
import Base.ExcelReader;
import Pages.LoginPage;
import Pages.ProductsPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class LogoutTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");
        excelReader = new ExcelReader("src/main/resources/LoginTestData.xlsx");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();

        validLogIn();
    }

    @Test(priority = 1)
    public void userCanLogout() {

        productsPage.clickMenu();
        productsPage.clickLogout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 2)
    public void userCannotGoBackAfterLogout() {

        productsPage.clickMenu();
        productsPage.clickLogout();
        driver.navigate().back();

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: You can only access '/inventory.html' when you are logged in.");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
