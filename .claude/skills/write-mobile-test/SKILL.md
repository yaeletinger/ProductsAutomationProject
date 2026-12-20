---
name: write-mobile-test
description: Use when writing, adding or changing Appium mobile UI tests in this project (Sauce Labs My Demo App, Android). Explains the 3-layer structure - locators in a View class, actions in a Flow class, and tests that only call Flow functions and assert - with templates and a checklist.
---

# Writing a mobile test in this project

The project uses a 3-layer Page Object structure. Every new test must follow it.

```
src/main/java/mobile/
  base/BaseScreen.java     generic actions: click, type, getText, getTexts, isDisplayed, scrollToId, parsePrice
  views/XxxView.java       LOCATORS ONLY
  flows/AppScreen.java     header actions shared by every screen (cart badge, openCart, openLogin)
  flows/XxxFlow.java       ACTIONS for one screen (uses the View locators)
src/test/java/mobile/
  base/BaseTest.java       creates/quits the driver, saves screenshot + page source on failure
  tests/XxxTests.java      TESTS: call Flow functions + assert
```

## Rules per layer

### View (`mobile/views/XxxView.java`)
- Only `public static final By` fields. No methods, no logic, no driver.
- Prefer, in this order: `AppiumBy.id(ID + "...")`, `AppiumBy.accessibilityId("...")`, then XPath only as a last resort.
- Use the prefix constant: `private static final String ID = "com.saucelabs.mydemoapp.android:id/";`
- Names are UPPER_SNAKE_CASE and describe the element: `LOGIN_BUTTON`, `USERNAME_INPUT`, `TOTAL_PRICE`.
- Add a short `/** */` comment when the element is not obvious (e.g. only shown when the cart is not empty).
- Elements shared by all screens (header/menu) go in `HeaderView` / `MenuView`, not in a screen View.

### Flow (`mobile/flows/XxxFlow.java`)
- `public class XxxFlow extends AppScreen` with constructor `public XxxFlow(AppiumDriver driver) { super(driver); }`.
- Use only `BaseScreen` helpers (`click`, `type`, `getText`, `getTexts`, `isDisplayed`, `scrollToId`, `parsePrice`). Never call `driver.findElement` directly. Never use `Thread.sleep`, because the helpers already wait.
- Use locators only from Views, never declare a `By` inside a Flow.
- **No assertions in Flows.** Flows return values (`String`, `int`, `BigDecimal`, `boolean`, `List<String>`), and the test decides.
- Method names are business actions: `loginAs`, `addToCart`, `openCart`, `getTotalPrice`, not `clickButton2`.
- Return type tells the test where the app is after the action:
  - stays on the same screen → `return this;` (allows chaining)
  - navigates to another screen → `return new OtherFlow(driver);`
- Every Flow has `isDisplayed()` that checks 1–2 stable elements of the screen.
- Convert UI text to real types inside the Flow ("$ 29.99" → `BigDecimal` with `parsePrice`, "2 Items" → `int`).
- Header actions (cart badge, open cart, open menu/login) belong in `AppScreen` so every Flow inherits them.

### Test (`mobile/tests/XxxTests.java`)
- `public class XxxTests extends BaseTest`, with `@DisplayName("Feature")` on the class.
- **Never** import `By`, `AppiumBy`, `WebElement`, or a View class. Never use `driver` except to create the first Flow.
- `@BeforeEach` creates the starting Flow and asserts that it is displayed.
- One behaviour per test. `@DisplayName` describes the expected behaviour in plain English.
- Structure: Arrange (navigate with Flows) → Act (one action) → Assert.
- Use `assertAll(...)` when checking several values of one result, and always give an assertion message.
- Test data goes in `private static final` constants at the top. Use `@ParameterizedTest` + `@CsvSource` for the same scenario with different data.
- Compare against values read from the app when possible (e.g. read the price on the details screen, then check the cart total), rather than hard-coding prices.

## Steps to add a new test

1. **Understand the scenario**: which screens it passes through, and what exactly is asserted.
2. **Check what already exists**: read the relevant `views/` and `flows/` files. Reuse existing methods, and do not duplicate them.
3. **Find missing locators**: look in the page source of the screen (from Appium Inspector, or from `target/failures/*.xml`, which is saved when a test fails). Take the `resource-id` or `content-desc`.
4. **Add locators** to the View (or create a new `XxxView`).
5. **Add Flow methods** (or create a new `XxxFlow extends AppScreen`) and return the right Flow.
6. **Write the test** using only Flow methods + JUnit assertions.
7. **Compile**: `mvn -q test-compile`.
8. **Run only the new test** (needs an emulator + Appium server running): `mvn test -Dtest=CartTests#addOneProductToCart`.
   If it fails, check `target/failures/<Class>_<method>.png` and `.xml`.

## Templates

`CheckoutView` / `CheckoutFlow` / `PaymentFlow` below are only examples of the shape, and their ids are made up. Always take real ids from the page source.

### View
```java
package mobile.views;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class CheckoutView {

    private static final String ID = "com.saucelabs.mydemoapp.android:id/";

    public static final By SCREEN_TITLE = AppiumBy.id(ID + "checkoutTitleTV");

    public static final By FULL_NAME_INPUT = AppiumBy.id(ID + "fullNameET");

    public static final By CONTINUE_BUTTON = AppiumBy.id(ID + "paymentBtn");
}
```

### Flow
```java
package mobile.flows;

import io.appium.java_client.AppiumDriver;
import mobile.views.CheckoutView;

public class CheckoutFlow extends AppScreen {

    public CheckoutFlow(AppiumDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return isDisplayed(CheckoutView.SCREEN_TITLE);
    }

    /** Stays on the same screen, so it returns this for chaining. */
    public CheckoutFlow enterFullName(String fullName) {
        type(CheckoutView.FULL_NAME_INPUT, fullName);
        return this;
    }

    /** Navigates, so it returns the next screen's Flow. */
    public PaymentFlow continueToPayment() {
        click(CheckoutView.CONTINUE_BUTTON);
        return new PaymentFlow(driver);
    }
}
```

### Test
```java
package mobile.tests;

import mobile.base.BaseTest;
import mobile.flows.CartFlow;
import mobile.flows.ProductsFlow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Cart")
public class CartTests extends BaseTest {

    private static final String PRODUCT = "Sauce Labs Backpack";

    private ProductsFlow products;

    @BeforeEach
    void openCatalog() {
        products = new ProductsFlow(driver);
        assertTrue(products.isDisplayed(), "App should open on the Products catalog");
    }

    @Test
    @DisplayName("Adding one product shows badge 1")
    void addOneProductShowsBadge() {
        CartFlow cart = products.openProduct(PRODUCT)   // Arrange
                .addToCart()                            // Act
                .openCart();

        assertEquals(1, cart.getCartBadgeCount(), "Cart badge after adding 1 item");  // Assert
    }
}
```

## Checklist before saying "done"

- [ ] No `By` / `AppiumBy` / `WebElement` / View import in the test class
- [ ] No `By` declared in a Flow, and all locators are in Views
- [ ] No assertions in Flows or Views
- [ ] No `Thread.sleep` anywhere
- [ ] Every Flow method that navigates returns the new screen's Flow
- [ ] New Flow has `isDisplayed()` and extends `AppScreen`
- [ ] Existing methods were reused, not duplicated
- [ ] Every assertion has a message, and the test has a `@DisplayName`
- [ ] `mvn -q test-compile` passes
- [ ] Told the user whether the test was actually run on a device, or only compiled
