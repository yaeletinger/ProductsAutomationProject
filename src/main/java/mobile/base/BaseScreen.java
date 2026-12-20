package mobile.base;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class BaseScreen {

    protected static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);
    protected static final Duration SHORT_TIMEOUT = Duration.ofSeconds(2);

    protected static final String APP_ID = "com.saucelabs.mydemoapp.android:id/";

    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BaseScreen(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    protected WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until at least one element is visible, then returns all matches. */
    protected List<WebElement> findElements(By locator) {
        findElement(locator);
        return driver.findElements(locator);
    }

    protected List<String> getTexts(By locator) {
        return findElements(locator).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    protected void click(By locator) {
        findElement(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return findElement(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return isDisplayed(locator, DEFAULT_TIMEOUT);
    }

    /** Waits up to {@code timeout} for the element; returns false instead of throwing. */
    protected boolean isDisplayed(By locator, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout)
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Scrolls the first scrollable container until the element with this resource-id is visible. */
    protected WebElement scrollToId(String resourceIdSuffix) {
        return driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                        + ".scrollIntoView(new UiSelector().resourceId(\"" + APP_ID + resourceIdSuffix + "\"))"));
    }

    /** "$ 29.99" -> 29.99 */
    protected static BigDecimal parsePrice(String priceText) {
        return new BigDecimal(priceText.replaceAll("[^0-9.]", ""));
    }
}
