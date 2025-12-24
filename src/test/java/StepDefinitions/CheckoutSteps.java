package StepDefinitions;

import Base.BaseTest;
import Pages.ProductsPage;
import Pages.CartPage;
import Pages.CheckoutPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class CheckoutSteps extends BaseTest {

    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @Given("User is logged in as {string}")
    public void user_is_logged_in_as(String username) {
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login(username, "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Given("User has {string} in the cart")
    public void user_has_product_in_the_cart(String productName) {
        productsPage.pickItemToAddToCart(productName);
        productsPage.clickOnShoppingCartButton();
        cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isProductInCart(), "Korpa ne sme biti prazna");
    }

    @When("User goes to the cart page")
    public void user_goes_to_the_cart_page() {
        // već smo u korpi nakon clickOnShoppingCartButton,
        // ovde samo osiguravamo objekat
        cartPage = new CartPage(driver);
    }

    @When("User clicks on checkout")
    public void user_clicks_on_checkout() {
        cartPage.clickOnCheckoutButton();
        checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(checkoutPage.isAtCheckoutStepOne(),
                "Not on checkout-step-one page");
    }

    @When("User fills checkout data with first name {string}, last name {string} and zip {string}")
    public void user_fills_checkout_data(String firstName, String lastName, String zip) {
        checkoutPage.fillUserData(firstName, lastName, zip);
        checkoutPage.clickContinue();
    }

    @When("User finishes the order")
    public void user_finishes_the_order() {
        checkoutPage.clickFinish();
    }

    @Then("User should see order confirmation")
    public void user_should_see_order_confirmation() {
        Assert.assertTrue(checkoutPage.isOrderCompleted(),
                "Order is not completed");
    }

}
