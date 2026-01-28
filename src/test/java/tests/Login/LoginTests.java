package tests.Login;

import base.BaseTest;
import base.DriverManager;
import com.fasterxml.jackson.databind.JsonNode;
import io.qameta.allure.*;
import org.testng.annotations.Test;
import pages.POM.LoginPage;
import utils.TestDataUtil;

@Epic("Login Feature")
@Feature("User Login")
public class LoginTests extends BaseTest {

    private LoginPage loginPage;

    @Test(groups = {"login","smoke", "regression"})
    @Story("Valid login")
    @Description("Verify user can login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Step("Login with username: {username}")
    public void validLoginTest() {
        loginPage = pageManager.getLoginPage();

        JsonNode data = TestDataUtil.getData("loginTestData","validLogin");

        Allure.addAttachment("Step", "Login with username and password");
        loginPage.login(
        data.get("username").asText(), data.get("password").asText()
        );
    }
}
