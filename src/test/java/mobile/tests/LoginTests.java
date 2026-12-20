package mobile.tests;

import mobile.base.BaseTest;
import mobile.flows.LoginFlow;
import mobile.flows.ProductsFlow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Login")
public class LoginTests extends BaseTest {

    /** Demo users listed on the app's own login screen. */
    private static final String VALID_USER = "bod@example.com";
    private static final String VALID_PASSWORD = "10203040";

    private LoginFlow login;

    @BeforeEach
    void openLogin() {
        login = new ProductsFlow(driver).openLogin();
        assertTrue(login.isDisplayed(), "Login screen should be displayed");
    }

    @Test
    @DisplayName("Valid user logs in and lands on the catalog")
    void validLoginOpensCatalog() {
        ProductsFlow products = login.loginAs(VALID_USER, VALID_PASSWORD);

        assertTrue(products.isDisplayed(), "Expected Products catalog after successful login");
    }

    @Test
    @DisplayName("Empty username shows 'Username is required'")
    void emptyUsernameShowsError() {
        login.enterCredentials("", VALID_PASSWORD).submit();

        assertEquals("Username is required", login.getUsernameError());
    }

    @ParameterizedTest(name = "[{index}] user=''{0}'' -> ''{2}''")
    @DisplayName("Invalid password / locked user shows the right error")
    @CsvSource(value = {
            "bod@example.com   | ''           | Password is required",
            "alice@example.com | 10203040     | Sorry this user has been locked out.",
            "bod@example.com   | wrongPass123 | Provided credentials do not match any user in this service."
    }, delimiter = '|')
    void invalidCredentialsShowPasswordError(String username, String password, String expectedError) {
        login.enterCredentials(username, password).submit();

        assertEquals(expectedError, login.getPasswordError());
    }
}
