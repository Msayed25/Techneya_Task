# Amazon Egypt UI Automation Task

This project contains automated UI tests for the required Amazon Egypt scenarios using **Java, Selenium WebDriver, TestNG, Maven, SHAFT Engine, and Allure Report**.

The tests are executed on: `https://www.amazon.eg/`

---

## Project Purpose

The project validates the following business scenarios:

1. Verify that a user cannot log in using a valid but unregistered email.
2. Verify that an item is added to the cart correctly.
3. Verify that a guest user cannot access `Your Orders` and `Your Addresses`, but can access `Your Lists`.

The project also includes:

- Assertions for all scenarios
- Automatic report generation
- Screenshot capture on test failure
- Page Object Model design pattern

---

## Implemented Test Scenarios

### Scenario 1: Unregistered Email Login

Verifies that a user cannot continue login using a valid but unregistered email.

**Test class:**

`LoginTest`

**Test method:**

`verifyUserCannotLoginWithUnregisteredEmail`

---

### Scenario 2: Add Item to Cart

Verifies that the selected item is added to the cart correctly.

The test validates:

- Product name
- Product price
- Quantity
- Subtotal

#### Configuration Required for Scenario 2

Scenario 2 requires valid Amazon account credentials.

Update the following file before running the test:

`src/main/resources/config.properties`

Add your credentials:

```properties
amazon.email=ENTER_YOUR_AMAZON_EMAIL
amazon.password=ENTER_YOUR_AMAZON_PASSWORD
```
**Test class:**

`CartTests`

**Test method:**

`verifyItemsAreAddedToCartCorrectly`

---

### Scenario 3: Guest Account Access

Verifies that a guest user:

- Cannot access `Your Orders`
- Cannot access `Your Addresses`
- Can access `Your Lists`

**Test class:**

`GuestAccountTests`

**Test method:**

`verifyGuestCannotAccessOrdersAndAddressesButCanAccessLists`

---

### Screenshot Failure Test

A dedicated test is included to intentionally fail and confirm that screenshots are captured correctly.

**Test class:**

`ScreenshotTest`

---

## Prerequisites

Before running the project, make sure the following are installed:

- JDK 21
- Maven
- Google Chrome
- Allure CLI, only if you want to view the Allure report locally

---

## Tech Stack

- Java 21
- Maven
- Selenium WebDriver
- TestNG
- SHAFT Engine
- Allure Report
- Google Chrome
