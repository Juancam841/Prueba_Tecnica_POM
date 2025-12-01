package runners;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberSerenityRunner;
import org.junit.runner.RunWith;

@RunWith(CucumberSerenityRunner.class)
@CucumberOptions(
        features = "src/test/resources/features/Cart.feature",
        glue = {"stepdefinitions", "runners"},
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class CartRunner {
}
