package mobile.views;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/** Catalog screen ("Products"). */
public class ProductsView {

    private static final String ID = "com.saucelabs.mydemoapp.android:id/";

    public static final By SCREEN_TITLE = AppiumBy.id(ID + "productTV");

    public static final By PRODUCT_TITLES = AppiumBy.id(ID + "titleTV");

    public static final By PRODUCT_PRICES = AppiumBy.id(ID + "priceTV");

    public static final By PRODUCT_IMAGES = AppiumBy.id(ID + "productIV");

    public static By productTitle(String title) {
        return AppiumBy.xpath("//*[@resource-id='" + ID + "titleTV' and @text='" + title + "']");
    }
}
