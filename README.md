#  SauceDemo UI Test Automation

**Saucedemo** (Swag Labs) is a demo e‑commerce website used for practicing UI test automation.  
This project automates the main user flows: login, products, cart, and checkout using Java, Selenium WebDriver, TestNG, and the Page Object Model (POM).


# Test Automation Framework

Automated UI test framework built with **Java**, **Selenium WebDriver**, and **TestNG**, following the **Page Object Model (POM)** design pattern.  
Cucumber (BDD) is used for selected business-critical scenarios.


---

## Prerequisites

Before running the tests, make sure you have the following installed:

- OS: Windows 10
- IDE: IntelliJ IDEA Community Edition
- Java: 17+
- Maven: 3.9.x
- Browsers:
    - Google Chrome (primary)
    - Firefox / Edge (also supported)

---

## Project Structure

```text
src
 └── test
     ├── java
     │   ├── base            # Base test classes & setup
     │   ├── pages           # Page Object classes
     │   ├── tests           # TestNG test classes
     │   ├── utils           # Utilities (drivers, waits, config)
     │   └── runners         # Cucumber runners
     └── resources
         ├── features        # Cucumber feature files
         └── testng.xml      # TestNG suite configuration



```

## Framework Design & Configuration

- Test methods are kept as clean and readable as possible;  
  most UI interactions are encapsulated within **Page Object** classes.
- Browser configuration is centralized in the `BaseTest` class:
    - Google Chrome, Firefox, and Microsoft Edge are supported.
    - Chrome password manager and password leak detection are disabled to prevent  
      the **“Change your password”** security popup from appearing during login.


## Test Coverage

### Login

- Successful login with `standard_user` and a valid password.  
  User is redirected to the inventory (products) page.
- Unsuccessful login with `locked_out_user`.  
  The correct error message is displayed and the user remains on the login page.

---

### Products & Cart

- Login with a valid user.
- Add a product (e.g. **Sauce Labs Backpack**) from the products page to the cart.
- Open the cart and verify that at least one item is present.

---

### Checkout Flow

- Login with `standard_user`.
- Add a product to the cart and navigate to the cart page.
- Click **Checkout** and fill in first name, last name, and ZIP/postal code.
- Continue and finish the order.
- Verify that the confirmation message **“Thank you for your order!”** is displayed.

---

### BDD 

For practice purposes, parts of the login and checkout flows are also described in Gherkin  
(`login.feature`, `checkout.feature`) and automated using step definition classes  
(`LoginSteps`, `CheckoutSteps`) with a TestNG runner (`TestRunner`).

The main regression suite is implemented using TestNG test classes in the `tests` package.

---

## How to Run the Tests

### From IDE (IntelliJ IDEA)

1. Open the project in IntelliJ IDEA.
2. To run all TestNG tests, right-click the `tests` package or `src/test/java` and select  
   **Run 'All Tests'**.
3. To run a specific test class (e.g. `LoginTest`), right-click the class and select  
   **Run 'LoginTest'**.

#### Running BDD Scenarios

- Right-click `runner/TestRunner.java` and select **Run 'TestRunner'**.
- Use tags in `@CucumberOptions` to control which scenarios are executed.

---

### From Command Line (Maven)

From the project root directory:

```bash
# Run all TestNG tests
  mvn clean test