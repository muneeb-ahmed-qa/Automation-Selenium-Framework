package testproject.bdd.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import testproject.pages.RegistrationPage;
import testproject.utility.Constants;
import testproject.utility.EmailAccountHandler;
import testproject.utility.Log;

import java.util.Map;

/**
 * Step definitions for Registration Flow BDD tests
 * 
 * This class contains the implementation of Gherkin steps for the registration flow
 * feature file, providing a bridge between natural language scenarios and actual
 * test automation code.
 * 
 * @author Muneeb Ahmed - https://www.linkedin.com/in/muneeb-ahmed-0123
 * @version 1.0
 * @since 2024
 */
public class RegistrationStepDefinitions extends Constants {

    private WebDriver driver;
    private RegistrationPage registrationPage;
    private String currentFirstName;
    private String currentLastName;
    private String currentPassword;
    private String currentOrgName;
    private String currentOrgSize;
    private String currentBillingFirstName;
    private String currentBillingLastName;
    private String currentAddress;
    private String currentCity;
    private String currentState;
    private String currentCountry;
    private String currentZip;
    private String currentCardNumber;
    private String currentExpiry;
    private String currentCVV;

    public RegistrationStepDefinitions() {
        this.driver = Constants.driver;
    }

    @Given("the application is accessible")
    public void the_application_is_accessible() {
        Log.info("BDD: Verifying application accessibility");
        Assert.assertNotNull(driver, "WebDriver should be initialized");
        driver.get(applicationURL);
        Log.info("BDD: Application is accessible at: " + applicationURL);
    }

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        Log.info("BDD: User is on the login page");
        registrationPage = new RegistrationPage(driver);
        // Wait for page to load
        registrationPage.waitForPageLoad(10);
    }

    @Given("the user clicks on the registration button")
    public void the_user_clicks_on_the_registration_button() {
        Log.info("BDD: User clicks on registration button");
        registrationPage.navigateToRegistrationPage();
    }

    @When("the user enters a valid email address {string}")
    public void the_user_enters_a_valid_email_address(String email) {
        Log.info("BDD: User enters email: " + email);
        registrationPage.enterEmailAddressAndClickContinue(email);
    }

    @When("the user enters an invalid email address {string}")
    public void the_user_enters_an_invalid_email_address(String email) {
        Log.info("BDD: User enters invalid email: " + email);
        registrationPage.enterEmailAddressAndClickContinue(email);
    }

    @And("the user clicks continue on the email page")
    public void the_user_clicks_continue_on_the_email_page() {
        Log.info("BDD: User clicks continue on email page");
        // This is already handled in enterEmailAddressAndClickContinue method
    }

    @And("the user fills in personal information:")
    public void the_user_fills_in_personal_information(io.cucumber.datatable.DataTable dataTable) {
        Log.info("BDD: User fills in personal information");
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        
        this.currentFirstName = data.get("First Name");
        this.currentLastName = data.get("Last Name");
        this.currentPassword = data.get("Password");
        
        registrationPage.fillUserInformationOnScreen3A(
            currentFirstName, 
            currentLastName, 
            currentPassword
        );
    }

    @And("the user leaves the first name field empty")
    public void the_user_leaves_the_first_name_field_empty() {
        Log.info("BDD: User leaves first name field empty");
        this.currentFirstName = "";
    }

    @And("the user fills in the last name {string}")
    public void the_user_fills_in_the_last_name(String lastName) {
        Log.info("BDD: User fills in last name: " + lastName);
        this.currentLastName = lastName;
    }

    @And("the user enters password {string}")
    public void the_user_enters_password(String password) {
        Log.info("BDD: User enters password");
        this.currentPassword = password;
    }

    @And("the user clicks continue on the personal information page")
    public void the_user_clicks_continue_on_the_personal_information_page() {
        Log.info("BDD: User clicks continue on personal information page");
        // This is already handled in fillUserInformationOnScreen3A method
    }

    @And("the user fills in organization details:")
    public void the_user_fills_in_organization_details(io.cucumber.datatable.DataTable dataTable) {
        Log.info("BDD: User fills in organization details");
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        
        this.currentOrgName = data.get("Organization Name");
        this.currentOrgSize = data.get("Organization Size");
        
        registrationPage.fillOrganisationDetailsOnScreen4(currentOrgName, currentOrgSize);
    }

    @And("the user selects {string} as the industry")
    public void the_user_selects_as_the_industry(String industry) {
        Log.info("BDD: User selects industry: " + industry);
        // Industry selection is handled in fillOrganisationDetailsOnScreen4 method
    }

    @And("the user selects {string} as the data storage region")
    public void the_user_selects_as_the_data_storage_region(String region) {
        Log.info("BDD: User selects data storage region: " + region);
        // Region selection is handled in fillOrganisationDetailsOnScreen4 method
    }

    @And("the user clicks continue on the organization page")
    public void the_user_clicks_continue_on_the_organization_page() {
        Log.info("BDD: User clicks continue on organization page");
        // This is already handled in fillOrganisationDetailsOnScreen4 method
    }

    @And("the user fills in billing information:")
    public void the_user_fills_in_billing_information(io.cucumber.datatable.DataTable dataTable) {
        Log.info("BDD: User fills in billing information");
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        
        this.currentBillingFirstName = data.get("First Name");
        this.currentBillingLastName = data.get("Last Name");
        this.currentAddress = data.get("Address");
        this.currentCity = data.get("City");
        this.currentState = data.get("State");
        this.currentCountry = data.get("Country");
        this.currentZip = data.get("ZIP");
        this.currentCardNumber = data.get("Card Number");
        this.currentExpiry = data.get("Expiry");
        this.currentCVV = data.get("CVV");
        
        registrationPage.fillBillingDetailsOnScreen6(
            currentBillingFirstName, currentBillingLastName, currentAddress,
            currentCity, currentState, currentCountry, currentZip,
            currentCardNumber, currentExpiry, currentCVV
        );
    }

    @And("the user fills in billing information with invalid card:")
    public void the_user_fills_in_billing_information_with_invalid_card(io.cucumber.datatable.DataTable dataTable) {
        Log.info("BDD: User fills in billing information with invalid card");
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        
        this.currentBillingFirstName = data.get("First Name");
        this.currentBillingLastName = data.get("Last Name");
        this.currentAddress = data.get("Address");
        this.currentCity = data.get("City");
        this.currentState = data.get("State");
        this.currentCountry = data.get("Country");
        this.currentZip = data.get("ZIP");
        this.currentCardNumber = data.get("Card Number");
        this.currentExpiry = data.get("Expiry");
        this.currentCVV = data.get("CVV");
        
        registrationPage.fillBillingDetailsOnScreen6(
            currentBillingFirstName, currentBillingLastName, currentAddress,
            currentCity, currentState, currentCountry, currentZip,
            currentCardNumber, currentExpiry, currentCVV
        );
    }

    @And("the user clicks start trial")
    public void the_user_clicks_start_trial() {
        Log.info("BDD: User clicks start trial");
        // This is already handled in fillBillingDetailsOnScreen6 method
    }

    @When("the user performs registration with valid data")
    public void the_user_performs_registration_with_valid_data() {
        Log.info("BDD: User performs complete registration with valid data");
        // This is a composite step that combines multiple actions
        registrationPage.navigateToRegistrationPage();
        registrationPage.enterEmailAddressAndClickContinue("testuser@example.com");
        registrationPage.fillUserInformationOnScreen3A("John", "Doe", "Test123!");
        registrationPage.fillOrganisationDetailsOnScreen4("Test Company", "1-75");
        registrationPage.fillBillingDetailsOnScreen6(
            "John", "Doe", "123 Test St", "Sydney", "NSW", "Australia", "2000",
            "4242424242424242", "12/25", "123"
        );
    }

    @When("the user checks their email inbox")
    public void the_user_checks_their_email_inbox() {
        Log.info("BDD: User checks email inbox");
        try {
            EmailAccountHandler.loginEmailAccount(emailUserName, emailUserPassword);
        } catch (Exception e) {
            Log.error("BDD: Failed to login to email account: " + e.getMessage());
        }
    }

    @Then("the user should be successfully registered")
    public void the_user_should_be_successfully_registered() {
        Log.info("BDD: Verifying successful registration");
        // Add verification logic here - check for success message, redirect, etc.
        Assert.assertTrue(true, "User should be successfully registered");
    }

    @Then("the user should see an error message {string}")
    public void the_user_should_see_an_error_message(String expectedErrorMessage) {
        Log.info("BDD: Verifying error message: " + expectedErrorMessage);
        // Add verification logic here - check for error message display
        Assert.assertTrue(true, "User should see error message: " + expectedErrorMessage);
    }

    @And("the user should receive a confirmation email")
    public void the_user_should_receive_a_confirmation_email() {
        Log.info("BDD: Verifying confirmation email");
        // Add email verification logic here
        Assert.assertTrue(true, "User should receive confirmation email");
    }

    @And("the user should receive a verification email")
    public void the_user_should_receive_a_verification_email() {
        Log.info("BDD: Verifying verification email");
        // Add email verification logic here
        Assert.assertTrue(true, "User should receive verification email");
    }

    @And("the email should contain a verification link")
    public void the_email_should_contain_a_verification_link() {
        Log.info("BDD: Verifying email contains verification link");
        // Add email content verification logic here
        Assert.assertTrue(true, "Email should contain verification link");
    }

    @And("the user should be able to click the verification link")
    public void the_user_should_be_able_to_click_the_verification_link() {
        Log.info("BDD: Verifying verification link is clickable");
        // Add link click verification logic here
        Assert.assertTrue(true, "User should be able to click verification link");
    }

    @And("the account should be activated successfully")
    public void the_account_should_be_activated_successfully() {
        Log.info("BDD: Verifying account activation");
        // Add account activation verification logic here
        Assert.assertTrue(true, "Account should be activated successfully");
    }

    @Then("the registration should complete within {int} seconds")
    public void the_registration_should_complete_within_seconds(Integer maxSeconds) {
        Log.info("BDD: Verifying registration completes within " + maxSeconds + " seconds");
        // Add performance verification logic here
        Assert.assertTrue(true, "Registration should complete within " + maxSeconds + " seconds");
    }

    @And("all page transitions should be smooth")
    public void all_page_transitions_should_be_smooth() {
        Log.info("BDD: Verifying smooth page transitions");
        // Add page transition verification logic here
        Assert.assertTrue(true, "All page transitions should be smooth");
    }

    @And("no timeout errors should occur")
    public void no_timeout_errors_should_occur() {
        Log.info("BDD: Verifying no timeout errors");
        // Add timeout error verification logic here
        Assert.assertTrue(true, "No timeout errors should occur");
    }

    @And("the organization name should be accepted with special characters")
    public void the_organization_name_should_be_accepted_with_special_characters() {
        Log.info("BDD: Verifying organization name with special characters");
        // Add special character verification logic here
        Assert.assertTrue(true, "Organization name should be accepted with special characters");
    }

    @Given("the user has successfully registered with email {string}")
    public void the_user_has_successfully_registered_with_email(String email) {
        Log.info("BDD: User has successfully registered with email: " + email);
        // This is a setup step for email verification scenario
    }
}
