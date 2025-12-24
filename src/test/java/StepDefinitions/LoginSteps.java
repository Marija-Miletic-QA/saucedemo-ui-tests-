package StepDefinitions;

import Base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps extends BaseTest {

    @Given("User is on the Swag Labs login page")
    public void user_is_on_the_swag_labs_login_page() {
        driver.navigate().to("https://www.saucedemo.com/");
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        loginPage.login(username, password);
    }

    @When("User clicks login button")
    public void user_clicks_login_button() {
        // Klik se već izvršio unutar login() – korak ostavljamo zbog Gherkina.
    }

    @Then("User should be redirected to inventory page")
    public void user_should_be_redirected_to_inventory_page() {
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://www.saucedemo.com/inventory.html");
    }

    @Then("User should see error {string}")
    public void user_should_see_error(String expectedError) {
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError));
    }

    @Then("User should remain on login page")
    public void user_should_remain_on_login_page() {
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://www.saucedemo.com/");
    }
}
