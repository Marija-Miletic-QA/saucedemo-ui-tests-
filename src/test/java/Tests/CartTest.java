package Tests;

import Base.BaseTest;
import Pages.CartPage;
import Pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void userCanCheckoutFromCart() {
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.pickItemToAddToCart("Sauce Labs Backpack");
        productsPage.clickOnShoppingCartButton();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isProductInCart());
        cartPage.clickOnCheckoutButton();

        // ovde kasnije dodaš CheckoutPage i assert za checkout-step-one
    }
}
