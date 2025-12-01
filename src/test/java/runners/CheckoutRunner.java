package runners;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberSerenityRunner;
import org.junit.runner.RunWith;

@RunWith(CucumberSerenityRunner.class)
@CucumberOptions(
        features = "src/test/resources/features/Checkout.feature",
        glue = {"stepdefinitions", "runners"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = "@E2E"
)
public class CheckoutRunner {
}
