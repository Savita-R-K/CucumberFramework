package runner;

import io.cucumber.core.options.CucumberOptionsAnnotationParser;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "steps",
        tags = "@regression or @DataTable",

//        TO GENERATE REPORTS
        plugin = {"pretty","html:target/cucumber-reports.html","json:target/cucumber.json"},

//        IF monochrome = true => TO PRINT CONSOLE OUTPUT IN PLAIN TEXT,
//        IF monochrome = false => Prints colorful output
        monochrome = true,

//        DEFINING STEP DEFINITIONS
//        snippets = CucumberOptions.SnippetType.CAMELCASE
        snippets = CucumberOptions.SnippetType.UNDERSCORE

//        RUN FEATURE FILE TO CHECK WHETHER EACH STEP HAVE CORRESPONDING STEP DEFINITION
//        dryRun=false
)

public class TestRunner extends AbstractTestNGCucumberTests {

}