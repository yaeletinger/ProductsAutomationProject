package mobile.flows;

import io.appium.java_client.AppiumDriver;
import mobile.views.CartView;

import java.math.BigDecimal;
import java.util.List;

public class CartFlow extends AppScreen {

    public CartFlow(AppiumDriver driver) {
        super(driver);
    }

    public List<String> getItemTitles() {
        return getTexts(CartView.ITEM_TITLES);
    }

    public int getItemQuantity() {
        return Integer.parseInt(getText(CartView.ITEM_QUANTITY).trim());
    }

    /** "2 Items" -> 2 */
    public int getTotalItems() {
        return Integer.parseInt(getText(CartView.TOTAL_ITEMS).replaceAll("\\D", ""));
    }

    public BigDecimal getTotalPrice() {
        return parsePrice(getText(CartView.TOTAL_PRICE));
    }

    public CartFlow removeFirstItem() {
        click(CartView.REMOVE_ITEM_BUTTON);
        return this;
    }

    public boolean isEmpty() {
        return isDisplayed(CartView.EMPTY_CART_TITLE)
                && "No Items".equals(getText(CartView.EMPTY_CART_TITLE));
    }

    public ProductsFlow goShopping() {
        click(CartView.GO_SHOPPING_BUTTON);
        return new ProductsFlow(driver);
    }
}
