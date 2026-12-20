package mobile.base;

import io.appium.java_client.android.AndroidDriver;
import mobile.driver.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.OutputType;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BaseTest {

    private static final Path FAILURE_DIR = Paths.get("target", "failures");

    protected AndroidDriver driver;

    /**
     * Runs right after the test method and BEFORE @AfterEach (so the driver is
     * still alive): on failure, saves a screenshot and the page source.
     */
    @RegisterExtension
    final AfterTestExecutionCallback saveArtifactsOnFailure = this::saveArtifactsIfFailed;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        driver = DriverFactory.createDriver();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void saveArtifactsIfFailed(ExtensionContext context) {
        if (context.getExecutionException().isEmpty() || driver == null) {
            return;
        }
        String name = context.getRequiredTestClass().getSimpleName() + "_"
                + context.getRequiredTestMethod().getName();
        try {
            Files.createDirectories(FAILURE_DIR);
            Files.write(FAILURE_DIR.resolve(name + ".png"),
                    driver.getScreenshotAs(OutputType.BYTES));
            Files.writeString(FAILURE_DIR.resolve(name + ".xml"),
                    driver.getPageSource(), StandardCharsets.UTF_8);
            System.out.println("Failure artifacts saved to " + FAILURE_DIR.toAbsolutePath());
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not save failure artifacts: " + e.getMessage());
        }
    }
}
