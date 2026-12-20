package mobile.tests;

import mobile.base.BaseTest;
import mobile.flows.ProductDetailsFlow;
import mobile.flows.ProductsFlow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Catalog")
public class ProductsTests extends BaseTest {

    private ProductsFlow products;

    @BeforeEach
    void openCatalog() {
        products = new ProductsFlow(driver);
        assertTrue(products.isDisplayed(), "App should open on the Products catalog");
    }

    @Test
    @DisplayName("Catalog shows products with titles, images and valid prices")
    void catalogShowsProducts() {
        List<String> titles = products.getVisibleProductTitles();
        List<BigDecimal> prices = products.getVisibleProductPrices();

        assertAll(
                () -> assertFalse(titles.isEmpty(), "Expected products in the catalog"),
                () -> assertTrue(titles.contains("Sauce Labs Backpack"),
                        "Expected 'Sauce Labs Backpack' in catalog, got: " + titles),
                () -> assertTrue(products.getVisibleProductImagesCount() > 0, "Expected product images"),
                () -> assertTrue(prices.stream().allMatch(p -> p.compareTo(BigDecimal.ZERO) > 0),
                        "Every price should be positive, got: " + prices)
        );
    }

    @Test
    @DisplayName("Product details show the same title and price as the catalog")
    void productDetailsMatchCatalog() {
        String title = products.getVisibleProductTitles().get(0);
        BigDecimal price = products.getVisibleProductPrices().get(0);

        ProductDetailsFlow details = products.openProduct(title);

        assertAll(
                () -> assertEquals(title, details.getTitle(), "Title on details screen"),
                () -> assertEquals(price, details.getPrice(), "Price on details screen"),
                () -> assertTrue(details.isProductImageDisplayed(), "Product image should be shown")
        );
    }
}
