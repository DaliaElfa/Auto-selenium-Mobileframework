package pages.POM;

import base.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import utils.ObjectsReaderManager;

public class LoginPage extends BasePage {
    private static String ClassName = "LoginPage";
    private static String ModuleName = "LoginPage";

    ThreadLocal<By> btn_login = new ThreadLocal<By>();
    ThreadLocal<By> txt_Password = new ThreadLocal<By>();
    ThreadLocal<By> txt_userName = new ThreadLocal<By>();

    public LoginPage(AppiumDriver driver) {
        super(driver);   // ✅ send driver to BasePage
        btn_login.set(ObjectsReaderManager.getBy("btn_login", ClassName, ModuleName));
        txt_Password.set(ObjectsReaderManager.getBy("txt_Password", ClassName, ModuleName));
        txt_userName.set(ObjectsReaderManager.getBy("txt_userName", ClassName, ModuleName));
    }

    public void login(String user, String pass) {
        type(txt_userName.get(),"user");
        type(txt_Password.get(),"1234");
        click(btn_login.get());
    }
}

