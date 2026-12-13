package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage extends BaseTest {

    public CheckoutCompletePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "complete-header")
    public WebElement confirmationMessage;

    @FindBy(id = "back-to-products")
    public WebElement backHomeButton;

    //---------------------------

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }

    public void clickBackHome() {
        backHomeButton.click();
    }
}
