package Testrunner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)

@CucumberOptions(
    features = "src/test/resources/Feature/Login.feature", // Correct path to feature file
    glue = {"stepdefinition"},                             // Step Definitions package
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html", 
        "json:target/cucumber.json",
        "junit:target/cucumber-reports.xml"
    },
    monochrome = true
	)


public class LogintestRunner {

}
