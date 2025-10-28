package testproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import testproject.utility.Log;

public class SignUpPage extends BasePage {

	public SignUpPage(WebDriver driver) {
		super(driver);
	}


	public void navigateToSignUpPage() {
		Log.info("SignUpPage:navigateToSignUpPage(): started");
		try {
			clickElement("signUpButtonOnLoginPage");
		} catch (Exception e) {
			softAssert.fail("SignUpPage:navigateToSignUpPage() failed " + e.getMessage());
			softAssert.assertAll();
		}
		
	}
	public void enterEmailAddressAndClickContinue(String email) {
		Log.info("SignUpPage:enterEmailAddressAndClickContinue(): started");
		try {
			Log.info("Entering Email");
			clickElement("enterEmailAddressFieldOnSignUpPage");
			writeText("enterEmailAddressFieldOnSignUpPage", email);
			Log.info("Clicking Continue Button");
			clickElement("continueButtonOnSignUpPage");
		} catch (Exception e) {
			softAssert.fail("SignUpPage:enterEmailAddressAndClickContinue() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}
	public void fillUserInformationOnP3AScreen(String firstName, String lastName, String password) {
		Log.info("SignUpPage:fillUserInformationOnP3AScreen(): started");
		try {
			Log.info("Entering First Name");
			clickElement("firstNameField");
			Log.info("Clicked on First Name Field");

			cleartext("firstNameField");
			Log.info("Cleared text in First Name Field");

			writeText("firstNameField", firstName);
			Log.info("Entered First Name: " + firstName);

			Log.info("Entering Last Name");
			clickElement("lastNameField");
			Log.info("Clicked on Last Name Field");

			cleartext("lastNameField");
			Log.info("Cleared text in Last Name Field");

			writeText("lastNameField", lastName);
			Log.info("Entered Last Name: " + lastName);

			Log.info("Entering Password");
			clickElement("passwordField");
			Log.info("Clicked on Password Field");

			cleartext("passwordField");
			Log.info("Cleared text in Password Field");

			writeText("passwordField", password + "123");
			Log.info("Entered Password");

			Log.info("Confirming Password");
			clickElement("confirmPasswordField");
			Log.info("Clicked on Confirm Password Field");

			cleartext("confirmPasswordField");
			Log.info("Cleared text in Confirm Password Field");

			writeText("confirmPasswordField", password + "123");
			Log.info("Re-entered Password in Confirm Password Field");

			Log.info("Clicking Continue Button");
			clickElement("continueButtonOnP3Screen");
			Log.info("Clicked Continue Button on P3 Screen");
		} catch (Exception e) {
			softAssert.fail("SignUpPage:fillUserInformationOnP3AScreen() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}
	public void fillOrganisationDetailsOnP4Screen(String orgName, String orgSize) {
		Log.info("SignUpPage:fillOrganisationDetailsOnP4Screen(): started");
		try {
			Log.info("Entering Organisation Name");
			clickElement("organisationNameField");
			Log.info("Clicked on Organisation Name Field");

			cleartext("organisationNameField");
			Log.info("Cleared text in Organisation Name Field");

			writeText("organisationNameField", orgName);
			Log.info("Entered Organisation Name: " + orgName);

			Log.info("Selecting Organisation Industry");
			clickElement("organisationIndustryDropdown");
			Log.info("Clicked on Organisation Industry Dropdown");

			clickElement("agricultureValueInTheOrganisationDropdown");
			Log.info("Selected Agriculture as Organisation Industry");

			Log.info("Selecting Organisation Size");
			clickElement("organisationSizeDropdown");
			Log.info("Clicked on Organisation Size Dropdown");


			WebElement orgSizeValue = driver.findElement(By.xpath("//span[normalize-space()='" + orgSize + "']"));
			orgSizeValue.click();
			Log.info("Selected Organisation Size: 1-75");

			Log.info("Selecting Data Storage Region");
			clickElement("dataStorageRegionDropdown");
			Log.info("Clicked on Data Storage Region Dropdown");

			clickElement("australiaOptionInTheDataStorageDropdown");
			Log.info("Selected Data Storage Region: Australia");

			Log.info("Verifying Continue Button Is Present Or Not");
			Assert.assertTrue(checkElementAvailable("continueButtonOnP4Screen"));
			clickElement("continueButtonOnP4Screen");
			Log.info("Continue Button is clicked on P4 Screen");
		} catch (Exception e) {
			softAssert.fail("SignUpPage:fillOrganisationDetailsOnP4Screen() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}
	public void fillBillingDetailsOnP6Screen(String firstName, String lastName, String address, String city, String state, String country, String zip, String cardNumber, String expiry, String cvv) {
		Log.info("SignUpPage:fillBillingDetailsOnP6Screen(): started");
		try {
			waitElementClickability("billingCountryDropdown", true);
			Log.info("Entering Billing First Name");
			writeText("billingFirstName", firstName);
			Log.info("Billing First Name Added Successfully");

			Log.info("Entering Billing Last Name");
			writeText("billingLastName", lastName);
			Log.info("Billing Last Name Added Successfully");

			Log.info("Entering Billing Address");
			writeText("billingAddress", address);
			Log.info("Billing Address Added Successfully");

			Log.info("Entering Billing City");
			writeText("billingCity", city);
			Log.info("Billing City Added Successfully");

			Log.info("Entering Billing State");
			writeText("billingState", state);
			Log.info("Billing State Added Successfully");

			Log.info("Selecting Billing Country");
			clickElement("billingCountryDropdown");
			WebElement countryDropdownValue = driver.findElement(By.xpath("//span[normalize-space()='" + country + "']"));
			countryDropdownValue.click();
			Log.info("Billing Country Selected Successfully");

			Log.info("Entering Billing Zip");
			writeText("billingZip", zip);
			Log.info("Billing Zip Added Successfully");

			Log.info("Entering Test Card Number");
			writeText("billingCardNumber", cardNumber);
			Log.info("Test Card Number Added Successfully");

			Log.info("Entering Test Card Expiry");
			writeText("billingCardExpiry", expiry);
			Log.info("Test Card Expiry Added Successfully");

			Log.info("Entering Test Card CVV");
			writeText("billingCVVExpiry", cvv);
			Log.info("Test Card CVV Added Successfully");

			Log.info("Clicking Start Trial Button");
			clickElement("startTrialButton");
			Log.info("Start Trial Button has been clicked on P6 Screen");
		} catch (Exception e) {
			softAssert.fail("SignUpPage:fillBillingDetailsOnP6Screen() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}

}
