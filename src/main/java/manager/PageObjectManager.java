package manager;


import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import pages.POM.HomePage;
import pages.POM.LoginPage;

public class PageObjectManager {

    private AppiumDriver driver;

    // Page instances (lazy loading)
    private LoginPage loginPage;
    private HomePage homePage;

    public PageObjectManager(AppiumDriver driver) {
        this.driver = driver;
    }

    public LoginPage getLoginPage() {
        return (loginPage == null) ? loginPage = new LoginPage(driver) : loginPage;
    }

    public HomePage getHomePage() {
        return (homePage == null) ? homePage = new HomePage(driver) : homePage;
    }
}
