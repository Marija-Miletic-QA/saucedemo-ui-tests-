package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class ProductsPage {

    private WebDriver driver;

    public ProductsPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addBackpackButton;

    @FindBy(className = "shopping_cart_link")
    public WebElement shoppingCartButton;

    @FindBy(className = "cart_item")
    public WebElement cartItem;

    @FindBy(className = "inventory_item")
    public List<WebElement> inventoryItemsList;

    @FindBy(className = "cart_item")
    public List<WebElement> cartItemsList;

    @FindBy(className = "bm-burger-button")
    public WebElement burgerButton;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutButton;

    @FindBy(css = ".shopping_cart_badge")
    public WebElement cartBadge;

    public int getCartBadgeCount() {
        return Integer.parseInt(cartBadge.getText());
    }

    public void clickOnShoppingCartButton(){
        shoppingCartButton.click();
    }

    public void pickItemToAddToCart(String inventoryName){
        for (WebElement item : inventoryItemsList){
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equals(inventoryName)){
                item.findElement(By.tagName("button")).click();
                break;
            }
        }
    }

    public void removeItemFromHomepage(String inventoryName){
        for (WebElement item : inventoryItemsList){
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equals(inventoryName)){
                item.findElement(By.tagName("button")).click();
                break;
            }
        }
    }

    public void removeItemFromCart(String inventoryName){
        for (WebElement cartItem : cartItemsList){
            String name = cartItem.findElement(By.className("inventory_item_name")).getText();
            if (name.equals(inventoryName)){
                cartItem.findElement(By.tagName("button")).click();
                break;
            }
        }
    }

    public void verifyAllProductsDisplayed() {
        Assert.assertEquals(inventoryItemsList.size(), 6, "Expected 6 products");
        for (WebElement item : inventoryItemsList) {
            Assert.assertTrue(item.isDisplayed(), "Product not visible");
        }
    }

    public void addAllItemsToCart() {
        for (WebElement item : inventoryItemsList) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (item.findElement(By.tagName("button")).getText().contains("Add")) {
                item.findElement(By.tagName("button")).click();
                System.out.println("Added: " + name);
            }
        }
    }


    public void clickOnBurgerButton(){
        burgerButton.click();
    }

    public void clickOnLogoutButton(){
        logoutButton.click();
    }
}
