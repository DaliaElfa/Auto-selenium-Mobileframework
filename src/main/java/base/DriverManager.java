package base;
import drivers.CloudPlatformDriverFactory;
import drivers.LocalDriverFactory;
import io.appium.java_client.AppiumDriver;
import utils.ConfigReader;
import java.net.MalformedURLException;

public class DriverManager {
    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static void initializeDriver() throws MalformedURLException {
        String runMode = ConfigReader.get("runMode");
        if (runMode.equalsIgnoreCase("browserstack")) {
            driver.set(CloudPlatformDriverFactory.createDriver());
        } else {
            driver.set(LocalDriverFactory.createDriver());
        }
    }

    public static AppiumDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) driver.get().quit();
    }
}
