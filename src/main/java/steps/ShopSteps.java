package steps;

import net.thucydides.core.annotations.Step;
import pageobjects.ShopPage;

public class ShopSteps {
    ShopPage shopPage = new ShopPage();

    /**
     * Opens the shop page, clicks on the item 1 and item 2 buttons, and goes to the cart.
     */
    @Step
    public void openShopPageAndSelectItems() {
        shopPage.clickearItem1();
        shopPage.clickearItem2();
        shopPage.clickearCart();
    }

    /**
     * Validates the text displayed on the shop page is the name of select product #1 and #2 in cart.
     * <p>Waits until the element with the text is visible for both products, then checks if the text matches with the name of select products #1 and #2.</p>
     */
    @Step
    public void validateTextOnScreen(String text1, String text2) {
        shopPage.validateTextOnScreen(text1);
        shopPage.validateTextOnScreen2(text2);
    }
}

