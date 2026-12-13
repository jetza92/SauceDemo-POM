package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage extends BaseTest {

    public CheckoutOverviewPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "inventory_item_name")
    public WebElement productName;

    @FindBy(id = "finish")
    public WebElement finishButton;

    //----------------------------


    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getProductName() {
        return productName.getText();
    }

    public void clickFinishButton() {
        finishButton.click();
    }
}
