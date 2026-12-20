package mobile.views;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class CartView {

    private static final String ID = "com.saucelabs.mydemoapp.android:id/";

    public static final By SCREEN_TITLE = AppiumBy.id(ID + "productTV");

    public static final By ITEM_TITLES = AppiumBy.id(ID + "titleTV");

    public static final By ITEM_QUANTITY = AppiumBy.id(ID + "noTV");

    public static final By REMOVE_ITEM_BUTTON = AppiumBy.accessibilityId("Removes product from cart");

    /** e.g. "2 Items" */
    public static final By TOTAL_ITEMS = AppiumBy.id(ID + "itemsTV");

    /** e.g. "$ 59.98" */
    public static final By TOTAL_PRICE = AppiumBy.id(ID + "totalPriceTV");

    public static final By PROCEED_TO_CHECKOUT = AppiumBy.accessibilityId("Confirms products for checkout");

    /** Shown when the cart is empty. */
    public static final By EMPTY_CART_TITLE = AppiumBy.id(ID + "noItemTitleTV");

    public static final By GO_SHOPPING_BUTTON = AppiumBy.id(ID + "shoppingBt");
}
