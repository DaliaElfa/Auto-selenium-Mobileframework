package drivers;

import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.remote.options.BaseOptions;
import utils.ConfigReader;

public class CapabilitiesManager {

    public static BaseOptions<?> getLocalOptions() {
        String platform = ConfigReader.get("platform");

        BaseOptions<?> options;

        if (platform.equalsIgnoreCase("android")) {
            // Android-specific options
            UiAutomator2Options androidOptions = new UiAutomator2Options();
            androidOptions.setPlatformName("Android");
            androidOptions.setAutomationName("UiAutomator2");
            androidOptions.setUdid(ConfigReader.get("udid"));
            androidOptions.setDeviceName(ConfigReader.get("deviceName"));
            String appPath = System.getProperty("user.dir") + ConfigReader.get("appPath");
            androidOptions.setApp(appPath);
            androidOptions.setAppPackage("sa.alrajhibank.smeapp");
            androidOptions.setAppActivity("sa.alrajhibank.smeapp.MainActivity");
            androidOptions.setAutoGrantPermissions(true);
            //androidOptions.setAutoAcceptAlerts(true);
            options = androidOptions;
        } else {
            // iOS-specific options
            XCUITestOptions iosOptions = new XCUITestOptions();
            iosOptions.setPlatformName("iOS");
            iosOptions.setAutomationName("XCUITest");
            iosOptions.setDeviceName(ConfigReader.get("deviceName"));
            iosOptions.setApp(ConfigReader.get("appPath"));
            options = iosOptions;
        }

        return options;
    }
}
