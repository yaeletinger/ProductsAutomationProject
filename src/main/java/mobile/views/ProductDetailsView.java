package mobile.views;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ProductDetailsView {

    private static final String ID = "com.saucelabs.mydemoapp.android:id/";

    public static final By PRODUCT_TITLE = AppiumBy.id(ID + "productTV");

    public static final By PRODUCT_PRICE = AppiumBy.id(ID + "priceTV");

    public static final By PRODUCT_IMAGE = AppiumBy.accessibilityId("Displays selected product");

    public static final By QUANTITY = AppiumBy.id(ID + "noTV");

    public static final By INCREASE_QUANTITY = AppiumBy.accessibilityId("Increase item quantity");

    /** Resource-id suffix of "Add to cart" - used for scrolling to it. */
    public static final String ADD_TO_CART_ID = "cartBt";
}
