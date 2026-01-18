package drivers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.options.BaseOptions;
import java.net.MalformedURLException;
import java.net.URL;

public class LocalDriverFactory {

    public static AppiumDriver createDriver() throws MalformedURLException {
        // Get options from CapabilitiesManager
        BaseOptions<?> options = CapabilitiesManager.getLocalOptions();
        URL url = new URL("http://127.0.0.1:4723/"); // make sure /wd/hub is included http://127.0.0.1:4723/wd/hub
        return new AppiumDriver(url, options);
    }
}
