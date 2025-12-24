package Tests;

import Base.BaseTest;
import Pages.CartPage;
import Pages.ProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void loginBeforeEachTest() {
        driver.get("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void testVerifyAllProductsDisplayed() {
        productsPage.verifyAllProductsDisplayed();
        //  Proverava da li se prikazuju svih 6 proizvoda
    }

    @Test
    public void testAddAllItemsToCart() {
        productsPage.addAllItemsToCart();
        // Dodaje sve proizvode u korpu + console log
        productsPage.clickOnShoppingCartButton();
        String title = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(title, "Your Cart", "Should be on cart page");
    }

    @Test
    public void testPickSpecificItemToCart() {
        productsPage.pickItemToAddToCart("Sauce Labs Backpack");

        // Proverava da li se pojavio cart badge
        Assert.assertTrue(driver.findElements(By.className("shopping_cart_badge")).size() > 0,
                "Cart badge should appear");
    }

    @Test
    public void testRemoveItemFromHomepage() {
        //  Dodaj pa ukloni - proveri promenu dugmeta
        productsPage.pickItemToAddToCart("Sauce Labs Backpack");
        productsPage.removeItemFromHomepage("Sauce Labs Backpack");
        Assert.assertTrue(productsPage.addBackpackButton.getText().contains("Add"),
                "Button should return to Add");
    }

    @Test
    public void testRemoveItemFromCart() {
        // Dodaj → idi u cart → ukloni → vrati se i proveri
        productsPage.pickItemToAddToCart("Sauce Labs Backpack");
        productsPage.clickOnShoppingCartButton();
        productsPage.removeItemFromCart("Sauce Labs Backpack");
        driver.navigate().back();  // Vrati se na Products
        Assert.assertTrue(productsPage.addBackpackButton.getText().contains("Add"),
                "Item should be removed from cart");
    }

    @Test
    public void testLogoutFunctionality() {
        productsPage.clickOnBurgerButton();
        productsPage.clickOnLogoutButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/",
                "Should be back on login page");
    }
}
