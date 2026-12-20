package mobile.flows;

import io.appium.java_client.AppiumDriver;
import mobile.views.ProductsView;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsFlow extends AppScreen {

    public ProductsFlow(AppiumDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return isDisplayed(ProductsView.SCREEN_TITLE)
                && "Products".equals(getText(ProductsView.SCREEN_TITLE));
    }

    /** Titles of the products currently visible on screen. */
    public List<String> getVisibleProductTitles() {
        return getTexts(ProductsView.PRODUCT_TITLES);
    }

    public List<BigDecimal> getVisibleProductPrices() {
        return getTexts(ProductsView.PRODUCT_PRICES).stream()
                .map(ProductsFlow::parsePrice)
                .collect(Collectors.toList());
    }

    public int getVisibleProductImagesCount() {
        return findElements(ProductsView.PRODUCT_IMAGES).size();
    }

    public ProductDetailsFlow openProduct(String title) {
        click(ProductsView.productTitle(title));
        return new ProductDetailsFlow(driver);
    }
}
