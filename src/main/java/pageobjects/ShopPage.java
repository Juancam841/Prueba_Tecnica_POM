package pageobjects;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ShopPage extends PageObject {

    private static By BTN_ITEM1 = By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']");
    private static By BTN_ITEM2 = By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']");
    private static By BTN_CART = By.xpath("//a[@class='shopping_cart_link']");
    private static By LBL_TT = By.xpath("//a[@id='item_4_title_link']");
    private static By LBL_TT2 = By.xpath("//a[@id='item_0_title_link']");

    /**
     * Clicks the item 1 button.
     * <p>Waits until the item 1 button is clickable, then clicks it.</p>
     */
    public void clickearItem1() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(ShopPage.getBtnItem1())));
        getDriver().findElement(ShopPage.getBtnItem1()).click();
    }

    /**
     * Clicks the item 2 button.
     * <p>Waits until the item 2 button is clickable, then clicks it.</p>
     */
    public void clickearItem2() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(ShopPage.getBtnItem2())));
        getDriver().findElement(ShopPage.getBtnItem2()).click();
    }

    /**
     * Clicks the cart button.
     * <p>Waits until the cart button is clickable, then clicks it.</p>
     */
    public void clickearCart() {
        waitForCondition().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(ShopPage.getBtnCart())));
        getDriver().findElement(ShopPage.getBtnCart()).click();
    }

    /**
     * Validates the text displayed on the shop page is the name of select product #1 in cart.
     * <p>Waits until the element with the text is visible, then checks if the text matches with the name of select product #1.</p
     */
    public void validateTextOnScreen(String text) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(ShopPage.getLblTt())));
        assert getDriver().findElement(ShopPage.getLblTt()).getText().contains(text);
    }

    /**
     * Validates the text displayed on the shop page is the name of select product #2 in cart.
     * <p>Waits until the element with the text is visible, then checks if the text matches with the name of select product #2.</p
     */
    public void validateTextOnScreen2(String text) {
        waitForCondition().until(ExpectedConditions.visibilityOf(getDriver().findElement(ShopPage.getLblTt2())));
        assert getDriver().findElement(ShopPage.getLblTt2()).getText().contains(text);
    }

    /**
     * Returns the By locator BTN_ITEM1.
     * <p>This locator identify the button for select product #1.</p>
     */
    public static By getBtnItem1() {
        return BTN_ITEM1;
    }

    /**
     * Returns the By locator BTN_ITEM2.
     * <p>This locator identify the button for select product #2.</p>
     */
    public static By getBtnItem2() {
        return BTN_ITEM2;
    }

    /**
     * Returns the By locator BTN_CART.
     * <p>This locator identify the button for select shop cart.</p>
     */
    public static By getBtnCart() {
        return BTN_CART;
    }

    /**
     * Returns the By locator LBL_TT.
     * <p>This locator identify the name for select product #1.</p>
     */
    public static By getLblTt() {
        return LBL_TT;
    }

    /**
     * Returns the By locator LBL_TT2.
     * <p>This locator identify the name for select product #2.</p>
     */
    public static By getLblTt2() {
        return LBL_TT2;
    }
}

