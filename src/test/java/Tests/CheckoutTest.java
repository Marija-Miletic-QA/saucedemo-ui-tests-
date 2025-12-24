package Tests;

import Base.BaseTest;
import Pages.ProductsPage;
import Pages.CartPage;
import Pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.nio.file.Files;



public class CheckoutTest extends BaseTest {



    @Test
    public void userCanCompleteCheckoutFlow() throws Exception {
        // 1. Login
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
        Thread.sleep(2000);


        // 2. Dodaj proizvod
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.pickItemToAddToCart("Sauce Labs Backpack");
        productsPage.clickOnShoppingCartButton();

        // 3. Idi na korpu i klikni Checkout
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isProductInCart(), "Korpa ne sme biti prazna");
        cartPage.clickOnCheckoutButton();

        // 4. Checkout stranica – popuni formu i završi
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(checkoutPage.isAtCheckoutStepOne(),
                "Nismo na checkout-step-one stranici");

        checkoutPage.fillUserData("Test", "User", "11000");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isOrderCompleted(),
                "Porudžbina nije uspešno završena");
    }
}
