package base;

import org.testng.annotations.*;
import utils.ConfigReader;

import java.net.MalformedURLException;

public class BaseTest {
    @Parameters({"platform", "runMode"})
    @BeforeMethod
    public void setUp(@Optional("android") String platform,
                      @Optional("local") String runMode) throws MalformedURLException {
        //ConfigReader.set("platform",platform);
        //ConfigReader.set("runMode",runMode);
        DriverManager.initializeDriver();
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
