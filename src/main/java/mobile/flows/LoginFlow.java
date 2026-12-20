package mobile.flows;

import io.appium.java_client.AppiumDriver;
import mobile.views.LoginView;

public class LoginFlow extends AppScreen {

    public LoginFlow(AppiumDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return isDisplayed(LoginView.SCREEN_TITLE) && isDisplayed(LoginView.LOGIN_BUTTON);
    }

    public LoginFlow enterCredentials(String username, String password) {
        type(LoginView.USERNAME_INPUT, username);
        type(LoginView.PASSWORD_INPUT, password);
        return this;
    }

    /** Taps Login. On success the app opens the catalog. */
    public void submit() {
        click(LoginView.LOGIN_BUTTON);
    }

    public ProductsFlow loginAs(String username, String password) {
        enterCredentials(username, password).submit();
        return new ProductsFlow(driver);
    }

    public String getUsernameError() {
        return getText(LoginView.USERNAME_ERROR);
    }

    public String getPasswordError() {
        return getText(LoginView.PASSWORD_ERROR);
    }
}
