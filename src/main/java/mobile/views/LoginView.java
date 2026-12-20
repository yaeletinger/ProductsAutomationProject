package mobile.views;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class LoginView {

    private static final String ID = "com.saucelabs.mydemoapp.android:id/";

    public static final By SCREEN_TITLE = AppiumBy.id(ID + "loginTV");

    public static final By USERNAME_INPUT = AppiumBy.id(ID + "nameET");

    public static final By PASSWORD_INPUT = AppiumBy.id(ID + "passwordET");

    public static final By LOGIN_BUTTON = AppiumBy.id(ID + "loginBtn");

    /** e.g. "Username is required" */
    public static final By USERNAME_ERROR = AppiumBy.id(ID + "nameErrorTV");

    /** e.g. "Password is required", "Sorry this user has been locked out." */
    public static final By PASSWORD_ERROR = AppiumBy.id(ID + "passwordErrorTV");
}
