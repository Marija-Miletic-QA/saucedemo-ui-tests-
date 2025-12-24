package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "checkout")
    public WebElement checkOutButton;

    @FindBy(id = "continue-shopping")
    public WebElement continueShoppingButton;

    @FindBy(className = "cart_item")
    public List<WebElement> cartItems;

    @FindBy(css = ".title")
    public WebElement cartTitle;

    public boolean isAtCartPage() {
        return cartTitle.getText().equals("Your Cart");
    }

    public boolean isProductInCart(){
        return !cartItems.isEmpty();
    }

    public void clickOnCheckoutButton(){
        checkOutButton.click();
    }
}
