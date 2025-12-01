package steps;

import models.ShopData;
import net.thucydides.core.annotations.Step;
import pageobjects.CheckoutPage;

public class CheckoutSteps {
    CheckoutPage checkoutPage = new CheckoutPage();

    /**
     * Navigates to the checkout page.
     */
    @Step
    public void CheckoutPage() {
        checkoutPage.pressCheckout();
    }

    /**
     * Fills the checkout form with the provided data
     * Data of user how name, lastname and zip code
     */
    @Step
    public void FillForm(ShopData shopData) {
        checkoutPage.enterName(shopData.getName());
        checkoutPage.enterLastName(shopData.getLastname());
        checkoutPage.enterZip(shopData.getZip());
        checkoutPage.clickearContinue();
    }

    /**
     * Validates the total price displayed on the checkout page and clicks the finish button.
    */
    @Step
    public void ValidatePrice(String total) {
        checkoutPage.validateTotal(total);
        checkoutPage.clickearFinish();
    }

    /**
     * Validates the finish message displayed on the checkout page for a successful shop.
     */
    @Step
    public void ValidateMessage(String message) {
        checkoutPage.validateFinish(message);
    }
}

