package mobile.views;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/** Side menu opened from the header. */
public class MenuView {

    public static final By LOGIN_ITEM = AppiumBy.accessibilityId("Login Menu Item");

    public static By item(String text) {
        return AppiumBy.xpath(
                "//*[@resource-id='com.saucelabs.mydemoapp.android:id/itemTV' and @text='" + text + "']");
    }
}
