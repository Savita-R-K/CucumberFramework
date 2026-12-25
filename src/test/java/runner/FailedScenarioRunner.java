package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "@target/failed-scenarios.txt",
        glue = "steps",
        plugin = {"pretty","html:target/rerun-report.html"},
        monochrome = true
)
public class FailedScenarioRunner extends AbstractTestNGCucumberTests {
}
