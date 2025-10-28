package testproject.tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import testproject.pages.*;
import testproject.utility.GmailAccountHandler;
import testproject.utility.Log;

import java.util.Map;

public class TestSignUpFlow extends BaseDriverTest {
	SignUpPage signup;

	@Test(dataProvider = "retrieveTestData")
	public void VerifySignUpFlowTillP6(Map<String, String> testDataMap) throws Exception {
		Log.startTestCase("TestUserSignup");

		testDataProvider = testDataMap;
		String signUpEmail = testDataProvider.get("Signup_Email");

		Log.info("Clear browser cookies.");
		driver.manage().deleteAllCookies();

		signup = new SignUpPage(driver);

		driver.get(testprojectURL);
		signup.navigateToSignUpPage();
		signup.enterEmailAddressAndClickContinue(signUpEmail);

		Log.info("Login to User's Gmail Account");
		GmailAccountHandler.loginGmailAccount(gmailUserName, gmailUserPassword);

		Log.info("Search for Unread user signup email for recipient email: "+signUpEmail);

		GmailAccountHandler.searchUnreadEmailAndClick("", signUpEmail, testDataProvider.get("Subject").trim(), testDataProvider.get("Email_Text").trim());

		signup.fillUserInformationOnP3AScreen(testDataProvider.get("FirstName"), testDataProvider.get("LastName"), apiPassword);
		signup.fillOrganisationDetailsOnP4Screen(testDataProvider.get("OrgName"), testDataProvider.get("OrgSize"));
		signup.fillBillingDetailsOnP6Screen(testDataProvider.get("BillingFirstName"), testDataProvider.get("BillingLastName"), testDataProvider.get("Address"), testDataProvider.get("City"), testDataProvider.get("State"), testDataProvider.get("Country"), testDataProvider.get("Zip"), testDataProvider.get("TestCardNumber"), testDataProvider.get("Expiry"), testDataProvider.get("CVV"));
	}

	@AfterTest
	public void afterTest() {
		Log.endTestCase(this.getClass().getSimpleName());
	}


}