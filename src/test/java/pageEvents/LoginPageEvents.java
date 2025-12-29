package pageEvents;

import org.testng.Assert;
import pageObjects.LoginPageElements;
import utils.ElementFetch;

public class LoginPageEvents {

    ElementFetch fetch = new ElementFetch();

    public void login(String email, String password) {
        fetch.waitAndGet("XPATH", LoginPageElements.EMAIL).sendKeys(email);
        fetch.waitAndGet("XPATH", LoginPageElements.PASSWORD).sendKeys(password);
        fetch.waitAndGet("XPATH", LoginPageElements.LOGIN_BUTTON).click();
    }

    public void verifyLoginSuccess() {
        Assert.assertTrue(
                fetch.waitAndGet("XPATH", LoginPageElements.DASHBOARD).isDisplayed(),
                "Login failed – Dashboard not visible"
        );
    }
}

