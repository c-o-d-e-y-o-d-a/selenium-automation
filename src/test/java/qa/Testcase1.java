package qa;

import base.BaseTest;
import org.testng.annotations.Test;
import pageEvents.HomePageEvents;
import pageEvents.LoginPageEvents;

public class Testcase1 extends BaseTest {

    HomePageEvents home = new HomePageEvents();
    LoginPageEvents login = new LoginPageEvents();

    @Test
    public void verifyValidLogin() {
        home.clickSignInButton();
        login.login("valid@email.com", "validPassword");
        login.verifyLoginSuccess();
    }
}


