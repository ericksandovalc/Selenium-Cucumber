package runner;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",  // Path to your feature files
        glue = "StepDef.StatHoliday",                          // Package with step definitions
        plugin = {"pretty", "html:target/cucumber-report.html"}, // Optionally: reports
        monochrome = true
)



public class TestRunner {
}
