package drivers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.options.BaseOptions;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import utils.BrowserStackConfig;
import java.net.MalformedURLException;
import java.net.URL;

public class BrowserStackDriverFactory {

    public static AppiumDriver createDriver() throws MalformedURLException {
        String platform = BrowserStackConfig.get("platform");
        BaseOptions<?> options;

        if (platform.equalsIgnoreCase("android")) {
            UiAutomator2Options androidOptions = new UiAutomator2Options();
            androidOptions.setDeviceName(BrowserStackConfig.get("device"));
            androidOptions.setPlatformVersion(BrowserStackConfig.get("os_version"));
            androidOptions.setApp(BrowserStackConfig.get("app"));
            androidOptions.setCapability("browserstack.user", BrowserStackConfig.get("user"));
            androidOptions.setCapability("browserstack.key", BrowserStackConfig.get("key"));
            options = androidOptions;
        } else {
            XCUITestOptions iosOptions = new XCUITestOptions();
            iosOptions.setDeviceName(BrowserStackConfig.get("device"));
            iosOptions.setPlatformVersion(BrowserStackConfig.get("os_version"));
            iosOptions.setApp(BrowserStackConfig.get("app"));
            iosOptions.setCapability("browserstack.user", BrowserStackConfig.get("user"));
            iosOptions.setCapability("browserstack.key", BrowserStackConfig.get("key"));
            options = iosOptions;
        }

        return new AppiumDriver(
                new URL("https://hub.browserstack.com/wd/hub"),
                options
        );
    }
}
