package mobile.flows;

import io.appium.java_client.AppiumDriver;
import mobile.base.BaseScreen;
import mobile.views.HeaderView;
import mobile.views.MenuView;

/** Actions on the header that exists on every screen of the app. */
public abstract class AppScreen extends BaseScreen {

    protected AppScreen(AppiumDriver driver) {
        super(driver);
    }

    /** Number shown on the cart icon; 0 when the badge is not shown. */
    public int getCartBadgeCount() {
        if (!isDisplayed(HeaderView.CART_BADGE, SHORT_TIMEOUT)) {
            return 0;
        }
        return Integer.parseInt(getText(HeaderView.CART_BADGE).trim());
    }

    public CartFlow openCart() {
        click(HeaderView.CART_BUTTON);
        return new CartFlow(driver);
    }

    public LoginFlow openLogin() {
        click(HeaderView.MENU_BUTTON);
        click(MenuView.LOGIN_ITEM);
        return new LoginFlow(driver);
    }
}
