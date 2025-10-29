package testproject.bdd;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import testproject.utility.Log;

/**
 * BDD Smoke Test Runner for critical registration scenarios
 * 
 * This runner focuses on smoke tests that verify the core registration
 * functionality works correctly. These tests should run quickly and
 * provide immediate feedback on critical issues.
 * 
 * @author Muneeb Ahmed - https://www.linkedin.com/in/muneeb-ahmed-0123
 * @version 1.0
 * @since 2024
 */
@CucumberOptions(
    features = "src/bdd-tests/resources/features",
    glue = {
        "testproject.bdd.stepdefinitions",
        "testproject.tests"
    },
    plugin = {
        "pretty",
        "html:target/cucumber-reports/smoke/html",
        "json:target/cucumber-reports/smoke/cucumber.json",
        "junit:target/cucumber-reports/smoke/cucumber.xml"
    },
    monochrome = true,
    dryRun = false,
    tags = "@smoke and @registration"
)
public class BDDSmokeTestRunner extends AbstractTestNGCucumberTests {

    @BeforeClass
    public void setUp() {
        Log.info("BDD Smoke Test Runner: Setting up smoke test execution");
        Log.info("BDD Smoke Test Runner: Running critical registration scenarios");
    }

    @AfterClass
    public void tearDown() {
        Log.info("BDD Smoke Test Runner: Smoke test execution completed");
    }
}
