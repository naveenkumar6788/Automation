package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
//    features = "src/test/resources/features/",
    features = "src/test/resources/features/Inventory.feature",
    glue = {"stepdefinitions", "hooks"},
    plugin = {"pretty", "html:target/cucumber-report.html"},
    monochrome = true,
    dryRun = true
//    tags = "@Title"
)
public class TestRunnerTest {

}
