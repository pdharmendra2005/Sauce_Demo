package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class InventoryPage {
    WebDriver driver;
    String highestItemName;

    @FindBy(className = "inventory_item")
    List<WebElement> products;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void findHighestPricedItem() {
        double highestPrice = 0.0;
        WebElement highestItem = null;

        for (WebElement product : products) {
            // Get price text and remove the $ sign
            String priceText = product.findElement(By.className("inventory_item_price"))
                    .getText()
                    .replace("$", "");
            double price = Double.parseDouble(priceText);


            // Check if this is the highest price
            if (price > highestPrice) {
                highestPrice = price;
                highestItem = product;
            }
        }

        System.out.println("Highest price: " + highestPrice);
        // You can also print the name of the highest priced item if needed
        if (highestItem != null) {
            String itemName = highestItem.findElement(By.className("inventory_item_name")).getText();
            System.out.println("Highest priced item: " + itemName);
        }
    }




    public void addHighestPricedItemToCart() {
        for (WebElement product : products) {
            String itemName = product.findElement(By.className("inventory_item_name")).getText();
            if (itemName.equals(highestItemName)) {
                product.findElement(By.tagName("button")).click();
                break;
            }
        }
    }

    public void goToCart() {
        cartIcon.click();
    }

    public String getHighestItemName() {
        return highestItemName;
    }
}
