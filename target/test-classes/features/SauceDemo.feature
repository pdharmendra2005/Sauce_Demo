Feature: Add highest priced product to cart on SauceDemo

  Scenario: Login and add highest priced product to cart
    Given I open the SauceDemo website
    When I login with username "standard_user" and password "secret_sauce"
    Then I identify the product with the highest price
    And I add that highest priced product to the cart
    Then I verify the highest priced product is added to the cart
