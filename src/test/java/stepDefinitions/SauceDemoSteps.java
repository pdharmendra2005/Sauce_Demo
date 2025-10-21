package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.*;
import stepDefinitions.Hooks;

public class SauceDemoSteps {

    WebDriver driver = Hooks.driver;
    LoginPage loginPage;
    InventoryPage inventoryPage;
    CartPage cartPage;

    @Given("I open the SauceDemo website")
    public void open_saucedemo_website() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("I login with username {string} and password {string}")
    public void login(String username, String password) {
        loginPage = new LoginPage(driver);
        loginPage.login(username, password);
    }

    @Then("I identify the product with the highest price")
    public void identify_highest_price_product() {
        inventoryPage = new InventoryPage(driver);
        inventoryPage.findHighestPricedItem();
    }

    @Then("I add that highest priced product to the cart")
    public void add_highest_priced_product_to_cart() {
        inventoryPage.addHighestPricedItemToCart();
    }

    @Then("I verify the highest priced product is added to the cart")
    public void verify_highest_priced_product_in_cart() {
        cartPage = new CartPage(driver);
        inventoryPage.goToCart();
        Assert.assertTrue("Highest priced item not found in cart", cartPage.verifyHighestItemInCart());

    }
}
