package pages.POM;

import base.BasePage;
import io.appium.java_client.AppiumDriver;
import utils.ObjectsReaderManager;

public class HomePage extends BasePage {

    public HomePage(AppiumDriver driver) {
        super(driver);   // ✅ send driver to BasePage
    }
}
