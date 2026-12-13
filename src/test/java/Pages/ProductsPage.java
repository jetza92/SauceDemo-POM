package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage extends BaseTest {

    public ProductsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addToCartButton;

    @FindBy(id = "remove-sauce-labs-backpack")
    public WebElement removeButton;

    @FindBy(className = "shopping_cart_link")
    public WebElement shoppingCartLink;

    @FindBy(className = "shopping_cart_badge")
    public WebElement shoppingCartBadge;

    @FindBy(id = "react-burger-menu-btn")
    public WebElement hamburgerMenuButton;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutButton;

    //----------------------------------

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public void clickRemove() {
        removeButton.click();
    }

    public void clickCart() {
        shoppingCartLink.click();
    }

    public String getCartBadge() {
        return shoppingCartBadge.getText();
    }

    public void clickMenu() {
        hamburgerMenuButton.click();
    }

    public void clickLogout() {
        logoutButton.click();
    }


}
