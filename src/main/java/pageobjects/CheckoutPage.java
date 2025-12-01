package pageobjects;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends PageObject {

    private static By BTN_CHECKOUT = By.xpath("//button[@id='checkout']");
    private static By TXT_NAME = By.xpath("//input[@id='first-name']"); //
    private static By TXT_LASTNAME = By.xpath("//input[@id='last-name']"); //
    private static By TXT_ZIP = By.xpath("//input[@id='postal-code']"); //
    private static By BTN_CONTINUE = By.xpath("//input[@id='continue']"); //
    private static By LBL_TOTAL = By.xpath("//div[@data-test='total-label']"); //
    private static By BTN_FINISH = By.xpath("//button[@id='finish']"); //
    private static By LBL_FINISH = By.xpath("//h2[@class='complete-header']"); //

    /**
     * Press the checkout button.
     * <p>Waits until the checkout button is clickable, then clicks it.</p>
     */
    public void pressCheckout() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(CheckoutPage.getBtnCheckout())));
        getDriver().findElement(CheckoutPage.getBtnCheckout()).click();
    }

    /**
     * Enter the name in the checkout form.
     * <p>Waits until the name field is visible, then sends the name to the field.</p>
     */
    public void enterName(String name) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(CheckoutPage.getTxtName())));
        getDriver().findElement(CheckoutPage.getTxtName()).sendKeys(name);
    }

    /**
     * Enter the last name in the checkout form.
     * <p>Waits until the last name field is visible, then sends the last name to the field.</p>
     */

    public void enterLastName(String lastname) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(CheckoutPage.getTxtLastname())));
        getDriver().findElement(CheckoutPage.getTxtLastname()).sendKeys(lastname);
    }

    /**
     * Enter the zip code in the checkout form.
     * <p>Waits until the zip code field is visible, then sends the zip code to the field.</p>
     */
    public void enterZip(String zip) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(CheckoutPage.getTxtZip())));
        getDriver().findElement(CheckoutPage.getTxtZip()).sendKeys(zip);
    }

    /**
     * Clicks the continue button.
     * <p>Waits until the continue button is clickable, then clicks it.</p>
     */
    public void clickearContinue() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(CheckoutPage.getBtnContinue())));
        getDriver().findElement(CheckoutPage.getBtnContinue()).click();
    }

    /**
     * Validates the total price displayed on the checkout page.
     * <p>Waits until the total price label is visible, then checks if the total price matches the given string.</p>
     */
    public void validateTotal(String total) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(CheckoutPage.getLblTotal())));
        assert getDriver().findElement(CheckoutPage.getLblTotal()).getText().equals(total);
    }

    /**
     * Clicks the finish button.
     * <p>Waits until the finish button is clickable, then clicks it.</p>
     */
    public void clickearFinish() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(CheckoutPage.getBtnFinish())));
        getDriver().findElement(CheckoutPage.getBtnFinish()).click();
    }

    /**
     * Validates the finish message displayed on the checkout page.
     * <p>Waits until the finish message label is visible, then checks if the finish message matches the given string.</p>
     */
    public void validateFinish(String finish) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(CheckoutPage.getLblFinish())));
        assert getDriver().findElement(CheckoutPage.getLblFinish()).getText().equals(finish.trim());
    }


    /**
     * Returns the By locator BTN_CHECKOUT.
     * <p>This locator identify for the checkout button.</p>
     */
    public static By getBtnCheckout() {
        return BTN_CHECKOUT;
    }

    /**
     * Returns the By locator TXT_NAME.
     * <p>This locator identify the name of the user to put on the checkout form.</p>
     */
    public static By getTxtName() {
        return TXT_NAME;
    }

    /**
     * Returns the By locator TXT_ZIP.
     * <p>This locator identify the zip code to put on the checkout form.</p>
     */
    public static By getTxtZip() {
        return TXT_ZIP;
    }

    /**
     * Returns the By locator TXT_LASTNAME.
     * <p>This locator identify the last name of the user to put on the checkout form.</p>
     */
    public static By getTxtLastname() {
        return TXT_LASTNAME;
    }

    /**
     * Returns the By locator BTN_CONTINUE.
     * <p>This locator identify the continue button on the checkout form.</p>
     */
    public static By getBtnContinue() {
        return BTN_CONTINUE;
    }

    /**
     * Returns the By locator LBL_TOTAL.
     * <p>This locator identify the total price displayed on the checkout page.</p>
     */
    public static By getLblTotal() {
        return LBL_TOTAL;
    }


    /**
     * Returns the By locator BTN_FINISH.
     * <p>This locator identify the finish button on the checkout page.</p>
     */
    public static By getBtnFinish() {
        return BTN_FINISH;
    }

    /**
     * Returns the By locator LBL_FINISH.
     * <p>This locator identify the finish message of a successful transaction on the checkout page.</p>
     */
    public static By getLblFinish() {
        return LBL_FINISH;
    }

}

