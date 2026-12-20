package mobile.views;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/** Top bar shown on every screen: menu, cart icon and cart badge. */
public class HeaderView {

    public static final By MENU_BUTTON = AppiumBy.accessibilityId("View menu");

    public static final By CART_BUTTON = AppiumBy.accessibilityId("View cart");

    /** Number on the cart icon - only present when the cart is not empty. */
    public static final By CART_BADGE = AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartTV");
}
