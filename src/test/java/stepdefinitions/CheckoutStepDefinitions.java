package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import steps.CheckoutSteps;
import steps.ShopSteps;
import models.ShopData;
import io.cucumber.datatable.DataTable;

public class CheckoutStepDefinitions {

    @Steps
    private CheckoutSteps checkoutSteps;


    /**
     * This method is used to begin a checkout.
     */
    @When("attempts to checkout")
    public void attemptsToCheckout() {
        checkoutSteps.CheckoutPage();
    }

    /**
     * This method is used to fill the checkout form.
     * It will receive the user data from the DataTable parameter and call the FillForm() method.
     * The DataTable containing the user data.
     */
    @When("user fill the checkout form")
    public void userFillTheCheckoutFormJohnDoe(DataTable table) {
        checkoutSteps.FillForm(ShopData.setData(table).get(0));
    }

    /**
     * This method is used to validate the checkout.
     * It will receive the message and total from the parameters and call the ValidatePrice() and ValidateMessage() methods.
     */
    @Then("will validate the checkout (.*) and (.*)$")
    public void willValidateTheCheckoutThankYouForYourOrder(String message, String total) {
        checkoutSteps.ValidatePrice(total);
        checkoutSteps.ValidateMessage(message);
    }
}
