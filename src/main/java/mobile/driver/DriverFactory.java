
package mobile.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class DriverFactory {

    public static AndroidDriver createDriver() throws MalformedURLException {

        Path apkPath = Paths.get(
                "src/test/resources/apps/mda-2.3.0-27.apk"
        ).toAbsolutePath();

        if (!apkPath.toFile().exists()) {
            throw new IllegalStateException(
                    "APK file not found: " + apkPath
            );
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("emulator-5554")
                .setApp(apkPath.toString())
                // false = clear app data before each session, so every test starts
                // clean (empty cart, logged out)
                .setNoReset(false)
                .setAutoGrantPermissions(true)
                .setAppWaitActivity("*")
                .setNewCommandTimeout(Duration.ofSeconds(120));

        URL appiumServerUrl = new URL("http://127.0.0.1:4723");
        return new AndroidDriver(appiumServerUrl, options);
    }

}
