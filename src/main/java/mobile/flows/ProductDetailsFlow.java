package mobile.flows;

import io.appium.java_client.AppiumDriver;
import mobile.views.ProductDetailsView;

import java.math.BigDecimal;

public class ProductDetailsFlow extends AppScreen {

    public ProductDetailsFlow(AppiumDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(ProductDetailsView.PRODUCT_TITLE);
    }

    public BigDecimal getPrice() {
        return parsePrice(getText(ProductDetailsView.PRODUCT_PRICE));
    }

    public boolean isProductImageDisplayed() {
        return isDisplayed(ProductDetailsView.PRODUCT_IMAGE);
    }

    public ProductDetailsFlow increaseQuantity(int times) {
        scrollToId(ProductDetailsView.ADD_TO_CART_ID);
        for (int i = 0; i < times; i++) {
            click(ProductDetailsView.INCREASE_QUANTITY);
        }
        return this;
    }

    public int getQuantity() {
        scrollToId(ProductDetailsView.ADD_TO_CART_ID);
        return Integer.parseInt(getText(ProductDetailsView.QUANTITY).trim());
    }

    public ProductDetailsFlow addToCart() {
        scrollToId(ProductDetailsView.ADD_TO_CART_ID).click();
        return this;
    }
}
