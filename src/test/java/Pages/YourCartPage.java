package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YourCartPage extends BaseTest {

    public YourCartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(id = "remove-sauce-labs-backpack")
    public WebElement removeButton;

    @FindBy(id = "checkout")
    public WebElement checkoutButton;

    //----------------------------

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void clickRemoveButton() {
        removeButton.click();
    }

    public void clickCheckoutButton() {
        checkoutButton.click();
    }
}
