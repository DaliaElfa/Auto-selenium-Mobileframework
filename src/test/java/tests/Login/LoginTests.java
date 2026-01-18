package tests.Login;

import base.BaseTest;
import base.DriverManager;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.annotations.Test;
import pages.POM.LoginPage;
import utils.TestDataUtil;

public class LoginTests extends BaseTest {

    @Test
    public void validLoginTest() {
        JsonNode data = TestDataUtil.getData("validLogin");

        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        loginPage.login(
        data.get("username").asText(),
                data.get("password").asText()
        );
    }
}
