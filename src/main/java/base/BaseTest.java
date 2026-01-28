package base;

import io.appium.java_client.AppiumDriver;
import manager.PageObjectManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.ConfigReader;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

import java.net.MalformedURLException;

@Listeners(utils.AllureTestListener.class)
public class BaseTest {
    protected AppiumDriver driver;
    protected PageObjectManager pageManager;

    @Parameters({"platform", "runMode"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("android") String platform,
                      @Optional("local") String runMode) throws MalformedURLException {
        //ConfigReader.set("platform",platform);
        //ConfigReader.set("runMode",runMode);
        DriverManager.initializeDriver();
        pageManager = new PageObjectManager(DriverManager.getDriver());
    }
    // Capture screenshot if test fails
    @AfterMethod(alwaysRun = true)
    public void attachScreenshot(ITestResult result) {
        if (result.getStatus() == ITestResult.SUCCESS) {
            return;
        }

        try {
            if (DriverManager.getDriver() != null) {
                byte[] screenshot =
                        ((TakesScreenshot) DriverManager.getDriver())
                                .getScreenshotAs(OutputType.BYTES);

                Allure.addAttachment(
                        "Screenshot - " + result.getName(),
                        new ByteArrayInputStream(screenshot)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @AfterMethod (alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
