package drivers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.options.BaseOptions;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import utils.CloudPlatformConfig;
import java.net.MalformedURLException;
import java.net.URL;

public class CloudPlatformDriverFactory {

    public static AppiumDriver createDriver() throws MalformedURLException {
        String platform = CloudPlatformConfig.get("platform");
        BaseOptions<?> options;

        if (platform.equalsIgnoreCase("android")) {
            UiAutomator2Options androidOptions = new UiAutomator2Options();
            androidOptions.setDeviceName(CloudPlatformConfig.get("device"));
            androidOptions.setPlatformVersion(CloudPlatformConfig.get("os_version"));
            androidOptions.setApp(CloudPlatformConfig.get("app"));
            androidOptions.setCapability("browserstack.user", CloudPlatformConfig.get("user"));
            androidOptions.setCapability("browserstack.key", CloudPlatformConfig.get("key"));
            options = androidOptions;
        } else {
            XCUITestOptions iosOptions = new XCUITestOptions();
            iosOptions.setDeviceName(CloudPlatformConfig.get("device"));
            iosOptions.setPlatformVersion(CloudPlatformConfig.get("os_version"));
            iosOptions.setApp(CloudPlatformConfig.get("app"));
            iosOptions.setCapability("browserstack.user", CloudPlatformConfig.get("user"));
            iosOptions.setCapability("browserstack.key", CloudPlatformConfig.get("key"));
            options = iosOptions;
        }

        return new AppiumDriver(
                new URL("https://hub.browserstack.com/wd/hub"),
                options
        );
    }
}
