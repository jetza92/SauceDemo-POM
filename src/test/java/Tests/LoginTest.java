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

public class LoginTest extends BaseTest {

    String validUsername, validPassword, invalidUsername, invalidPassword, lockedOutUser;
    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");
        excelReader = new ExcelReader("src/main/resources/LoginTestData.xlsx");

        loginPage = new LoginPage();
        productsPage = new ProductsPage();

        validUsername = excelReader.getStringData("LoginData", 1, 0);
        validPassword = excelReader.getStringData("LoginData", 1, 1);
        invalidUsername = excelReader.getStringData("LoginData", 2, 0);
        invalidPassword = excelReader.getStringData("LoginData", 3, 1);
        lockedOutUser = excelReader.getStringData("LoginData", 7, 0);
    }

    @Test(priority = 1)
    public void verifyThatUserCanLogInWithValidCredentials() throws IOException {

        validLogIn();

        Assert.assertEquals(productsPage.getPageTitle(), "Products");
        Assert.assertTrue(productsPage.addToCartButton.isDisplayed());

    }

    @Test(priority = 2)
    public void verifyThatUserCannotLogInWithInvalidUsername() {

        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 3)
    public void verifyThatUserCannotLogInWithInvalidPassword() {

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(invalidPassword);
        loginPage.clickOnLoginButton();

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 4)
    public void verifyThatUserCannotLogInWithEmptyUsernameField() {

        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 5)
    public void verifyThatUserCannotLogInWithEmptyPasswordField() {

        loginPage.inputUsername(validUsername);
        loginPage.clickOnLoginButton();

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 6)
    public void verifyThatUserCannotLogInWithEmptyUsernameAndPasswordFields() {

        loginPage.clickOnLoginButton();

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 7)
    public void verifyYhatLockedOutUserCannotLogIn() {

        loginPage.inputUsername(lockedOutUser);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.");
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
