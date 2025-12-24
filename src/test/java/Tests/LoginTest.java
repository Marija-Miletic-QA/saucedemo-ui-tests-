package Tests;

import Base.BaseTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void lockedOutUserCannotLogin() {
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://www.saucedemo.com/");
    }
}