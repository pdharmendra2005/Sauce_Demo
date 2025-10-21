package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CartPage {
    WebDriver driver;

    @FindBy(className = "inventory_item_name")
    List<WebElement> cartItems;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean verifyHighestItemInCart() {
        for (WebElement item : cartItems) {
            if (item.getText().contains("Sauce")) {
                return true;
            }
        }
        return false;
    }
}
