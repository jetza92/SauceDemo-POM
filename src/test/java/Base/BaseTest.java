package Base;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.IOException;

public class BaseTest {

    public static WebDriver driver;
    public WebDriverWait wait;
    public ExcelReader excelReader;
    public LoginPage loginPage;
    public ProductsPage productsPage;
    public YourCartPage yourCartPage;
    public CheckoutYourInformationPage checkoutYourInformationPage;
    public CheckoutOverviewPage checkoutOverviewPage;
    public CheckoutCompletePage checkoutCompletePage;

    String validUsername, validPassword;

    public void validLogIn() throws IOException {
        excelReader = new ExcelReader("src/main/resources/LoginTestData.xlsx");

        validUsername = excelReader.getStringData("LoginData", 1, 0);
        validPassword = excelReader.getStringData("LoginData", 1, 1);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();
    }
}
