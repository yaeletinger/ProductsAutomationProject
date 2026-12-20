package mobile.tests;

import mobile.base.BaseTest;
import mobile.flows.CartFlow;
import mobile.flows.ProductDetailsFlow;
import mobile.flows.ProductsFlow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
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
    @DisplayName("Cart is empty on a fresh app start")
    void cartIsEmptyOnStart() {
        assertEquals(0, products.getCartBadgeCount(), "Cart badge should not be shown");

        CartFlow cart = products.openCart();

        assertTrue(cart.isEmpty(), "Expected 'No Items' empty cart screen");
    }

    @Test
    @DisplayName("Adding one product updates the badge, cart item and total")
    void addOneProductToCart() {
        ProductDetailsFlow details = products.openProduct(PRODUCT);
        BigDecimal price = details.getPrice();

        details.addToCart();

        assertEquals(1, details.getCartBadgeCount(), "Cart badge after adding 1 item");

        CartFlow cart = details.openCart();
        List<String> items = cart.getItemTitles();

        assertAll(
                () -> assertEquals(List.of(PRODUCT), items, "Items in cart"),
                () -> assertEquals(1, cart.getItemQuantity(), "Item quantity"),
                () -> assertEquals(1, cart.getTotalItems(), "Total items"),
                () -> assertEquals(price, cart.getTotalPrice(), "Total price")
        );
    }

    @Test
    @DisplayName("Adding quantity 2 doubles the total price")
    void addProductWithQuantityTwo() {
        ProductDetailsFlow details = products.openProduct(PRODUCT);
        BigDecimal price = details.getPrice();

        details.increaseQuantity(1);
        assertEquals(2, details.getQuantity(), "Quantity on details screen");
        details.addToCart();

        assertEquals(2, details.getCartBadgeCount(), "Cart badge after adding 2 items");

        CartFlow cart = details.openCart();

        assertAll(
                () -> assertEquals(2, cart.getItemQuantity(), "Item quantity"),
                () -> assertEquals(2, cart.getTotalItems(), "Total items"),
                () -> assertEquals(price.multiply(BigDecimal.valueOf(2)), cart.getTotalPrice(),
                        "Total price should be 2 x unit price")
        );
    }

    @Test
    @DisplayName("Removing the only item empties the cart")
    void removeItemEmptiesCart() {
        CartFlow cart = products.openProduct(PRODUCT)
                .addToCart()
                .openCart();

        cart.removeFirstItem();

        assertAll(
                () -> assertTrue(cart.isEmpty(), "Expected 'No Items' after removing the item"),
                () -> assertEquals(0, cart.getCartBadgeCount(), "Cart badge should disappear")
        );
    }
}
