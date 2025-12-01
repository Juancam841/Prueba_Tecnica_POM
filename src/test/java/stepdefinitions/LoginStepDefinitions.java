package stepdefinitions;

import models.UserData;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import steps.LoginSteps;


public class LoginStepDefinitions {

    @Steps
    private LoginSteps loginSteps;


    /**
     * Navigates to the app page.
     * This step is used to navigate to the app page.
     */
    @Given("the user is on the serenity demo page")
    public void theUserIsOnTheSerenityDemoPage() {
        loginSteps.OpenTheWebSite(utils.GlobalData.baseUrl);
    }


    /**
     * Attempts to log in with the provided user data.
     * DataTable object containing user data provider on feature
     */
    @When("attempts to log in")
    public void attemptsToLogIn(DataTable table) {
        loginSteps.login(UserData.setData(table).get(0));
    }


    /**
     * Validates the text on screen.
     */
    @Then("^will validate the text on screen (.*)$")
    public void willValidateTheTextOnScreenMessage(String text) {
        loginSteps.validateTextOnScreen(text);
    }
}
