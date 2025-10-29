package testproject.bdd;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import testproject.utility.Constants;
import testproject.utility.Log;

/**
 * BDD Test Runner for Cucumber tests
 * 
 * This class serves as the main entry point for running BDD tests using Cucumber
 * with TestNG integration. It configures the test execution parameters and
 * manages the test lifecycle.
 * 
 * Features:
 * - Cucumber TestNG integration
 * - Comprehensive reporting
 * - Parallel execution support
 * - Tag-based test filtering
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
        "html:target/cucumber-reports/html",
        "json:target/cucumber-reports/cucumber.json",
        "junit:target/cucumber-reports/cucumber.xml",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    monochrome = true,
    dryRun = false,
    tags = "@registration"
)
public class BDDTestRunner extends AbstractTestNGCucumberTests {

    @BeforeClass
    public void setUp() {
        Log.info("BDD Test Runner: Setting up BDD test execution");
        Log.info("BDD Test Runner: Initializing test environment");
        
        // Initialize any BDD-specific setup here
        if (Constants.driver == null) {
            Log.warn("BDD Test Runner: WebDriver not initialized. Please ensure BaseDriverTest setup is complete.");
        }
        
        Log.info("BDD Test Runner: BDD test environment ready");
    }

    @AfterClass
    public void tearDown() {
        Log.info("BDD Test Runner: Tearing down BDD test execution");
        
        // Clean up any BDD-specific resources here
        Log.info("BDD Test Runner: BDD test execution completed");
    }
}
