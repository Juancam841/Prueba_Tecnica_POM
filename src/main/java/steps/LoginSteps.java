package steps;

import models.UserData;
import pageobjects.LoginPage;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.core.Serenity.getDriver;

public class LoginSteps {
    LoginPage loginPage = new LoginPage();

    /**
     * Opens the website with the given URL.
     */
    @Step
    public void OpenTheWebSite(String url) {
        getDriver().get(url);
    }

    /**
     * Logs in with the given user data.
     * The data are username and password
     */
    @Step
    public void login(UserData userData) {
        loginPage.enterUserName(userData.getUser());
        loginPage.enterPass(userData.getPass());
        loginPage.clickearSubmit();
    }

    /**
     * Validates the text displayed on the login page.
     * It compares the text with the expected text.
     */
    @Step
    public void validateTextOnScreen(String text) {
        loginPage.validateTextOnScreen(text);
    }
}

