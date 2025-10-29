package testproject.tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import testproject.pages.*;
import testproject.utility.EmailAccountHandler;
import testproject.utility.Log;

import java.util.Map;

public class TestRegistrationFlow extends BaseDriverTest {
	RegistrationPage registration;

	@Test(dataProvider = "retrieveTestData")
	public void verifyRegistrationFlowTillP6(Map<String, String> testDataMap) throws Exception {
		Log.startTestCase("TestUserRegistration");

		testDataProvider = testDataMap;
		String registrationEmail = testDataProvider.get("Signup_Email");

		Log.info("Clear browser cookies.");
		driver.manage().deleteAllCookies();

		registration = new RegistrationPage(driver);

		driver.get(applicationURL);
		registration.navigateToRegistrationPage();
		registration.enterEmailAddressAndClickContinue(registrationEmail);

		Log.info("Login to User's Email Account");
		EmailAccountHandler.loginEmailAccount(emailUserName, emailUserPassword);

		Log.info("Search for Unread user registration email for recipient email: "+registrationEmail);

		EmailAccountHandler.searchUnreadEmailAndClick("", registrationEmail, testDataProvider.get("Subject").trim(), testDataProvider.get("Email_Text").trim());

		registration.fillUserInformationOnScreen3A(testDataProvider.get("FirstName"), testDataProvider.get("LastName"), apiPassword);
		registration.fillOrganisationDetailsOnScreen4(testDataProvider.get("OrgName"), testDataProvider.get("OrgSize"));
		registration.fillBillingDetailsOnScreen6(testDataProvider.get("BillingFirstName"), testDataProvider.get("BillingLastName"), testDataProvider.get("Address"), testDataProvider.get("City"), testDataProvider.get("State"), testDataProvider.get("Country"), testDataProvider.get("Zip"), testDataProvider.get("TestCardNumber"), testDataProvider.get("Expiry"), testDataProvider.get("CVV"));
	}

	@AfterTest
	public void afterTest() {
		Log.endTestCase(this.getClass().getSimpleName());
	}


}