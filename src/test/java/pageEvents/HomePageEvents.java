package pageEvents;

import pageObjects.HomePageElements;
import utils.ElementFetch;

public class HomePageEvents {

    ElementFetch elementFetch = new ElementFetch();

    public void clickSignInButton() {
        elementFetch
                .getWebElement("XPATH",
                        HomePageElements.signInButtonText)
                .click();
    }
}
