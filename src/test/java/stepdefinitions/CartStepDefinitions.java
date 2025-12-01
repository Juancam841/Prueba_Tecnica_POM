package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import steps.ShopSteps;


public class CartStepDefinitions {


    @Steps
    private ShopSteps shopSteps;

    /**
     * Opens the shop page, clicks on the item 1 and item 2 buttons, and goes to the cart.
     */
    @When("user select item")
    public void userSelectItem() {
        shopSteps.openShopPageAndSelectItems();
    }

    /**
     * Validates the text displayed on the shop page is the name of select product #1
     * and #2 in cart.
     */
    @Then("will validate the selected items (.*) and (.*)$")
    public void willValidateTheSelectedItems(String text1, String text2) {
        shopSteps.validateTextOnScreen(text1, text2);
    }
}
