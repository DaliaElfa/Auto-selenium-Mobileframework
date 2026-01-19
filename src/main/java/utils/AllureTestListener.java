package utils;

import base.DriverManager;
import io.qameta.allure.listener.TestLifecycleListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class AllureTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        if (DriverManager.getDriver() != null) {
            ReportManager.attachScreenshotToAllure(
                    DriverManager.getDriver()
            );
        }
        ReportManager.attachText("Test Failed: " + result.getName());
    }
}

