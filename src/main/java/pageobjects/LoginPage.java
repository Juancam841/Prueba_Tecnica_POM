package pageobjects;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends PageObject {
    private static By TXT_USER = By.xpath("//input[@id='user-name']");
    private static By TXT_PASS = By.xpath("//input[@id='password']");
    private static By BTN_SUBMIT = By.xpath("//input[@id='login-button']");
    private static By LBL_VALIDATION = By.xpath("//div[@class='app_logo']");

    /**
     * Enter the username in the login form.
     * <p>Waits until the username field is visible, then clears the field and sends the username to the field.</p>
     */
    public void enterUserName(String usuario) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(LoginPage.getTxtUser())));
        getDriver().findElement(LoginPage.getTxtUser()).clear();
        getDriver().findElement(LoginPage.getTxtUser()).sendKeys(usuario);
    }


    /**
     * Enter the password in the login form.
     * <p>Waits until the password field is visible, then clears the field and sends the password to the field.</p>
     */
    public void enterPass(String pass) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(LoginPage.getTxtPass())));
        getDriver().findElement(LoginPage.getTxtPass()).clear();
        getDriver().findElement(LoginPage.getTxtPass()).sendKeys(pass);
    }

    /**
     * Clicks the submit button.
     * <p>Waits until the submit button is clickable, then clicks it.</p>
     */
    public void clickearSubmit() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(LoginPage.getBtnSubmit())));
        getDriver().findElement(LoginPage.getBtnSubmit()).click();
    }

    /**
     * Validates the text displayed on the login page.
     * <p>Waits until the validation text label is visible, then checks if the validation text matches the given string.</p>
     */
    public void validateTextOnScreen(String text) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(LoginPage.getTxtValidation())));
        assert getDriver().findElement(LoginPage.getTxtValidation()).getText().contains(text);
    }

    /**
     * Returns the By locator TXT_USER.
     * <p>This locator identify the user name field on the login page.</p>
     */
    public static By getTxtUser() {
        return TXT_USER;
    }

    /**
     * Returns the By locator TXT_PASS.
     * <p>This locator identify the password field on the login page.</p>
     */
    public static By getTxtPass() {
        return TXT_PASS;
    }

    /**
     * Returns the By locator BTN_SUBMIT.
     * <p>This locator identify the submit button on the login page.</p>
     */
    public static By getBtnSubmit() {
        return BTN_SUBMIT;
    }

    /**
     * Returns the By locator LBL_VALIDATION.
     * <p>This locator identify the validation text label on the login page.</p>
     */
    public static By getTxtValidation() {
        return LBL_VALIDATION;
    }
}

