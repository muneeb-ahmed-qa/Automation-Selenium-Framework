package testproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import testproject.utility.Log;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
	}


	public void navigateToRegistrationPage() {
		Log.info("RegistrationPage:navigateToRegistrationPage(): started");
		try {
			// Wait for page to load completely before proceeding
			waitForPageLoad(10);
			
			// Use dynamic wait for sign up button to be clickable
			WebElement registrationButton = waitForElementClickableDynamic("registrationButtonOnLoginPage", 15);
			if (registrationButton != null) {
				registrationButton.click();
				Log.info("Successfully clicked on Registration button");
			} else {
				softAssert.fail("Registration button not found or not clickable");
			}
		} catch (Exception e) {
			softAssert.fail("RegistrationPage:navigateToRegistrationPage() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}
	public void enterEmailAddressAndClickContinue(String email) {
		Log.info("RegistrationPage:enterEmailAddressAndClickContinue(): started");
		try {
			Log.info("Entering Email");
			
			// Wait for email field to be visible and clickable
			WebElement emailField = waitForElementDynamic("enterEmailAddressFieldOnRegistrationPage", 10, 500);
			if (emailField != null) {
				emailField.click();
				emailField.clear();
				emailField.sendKeys(email);
				Log.info("Email entered successfully: " + email);
				
				// Wait for continue button to be clickable
				WebElement continueButton = waitForElementClickableDynamic("continueButtonOnRegistrationPage", 10);
				if (continueButton != null) {
					continueButton.click();
					Log.info("Continue button clicked successfully");
					
					// Wait for next page to load
					waitForPageLoad(10);
				} else {
					softAssert.fail("Continue button not found or not clickable");
				}
			} else {
				softAssert.fail("Email field not found or not visible");
			}
		} catch (Exception e) {
			softAssert.fail("RegistrationPage:enterEmailAddressAndClickContinue() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}
	public void fillUserInformationOnScreen3A(String firstName, String lastName, String password) {
		Log.info("RegistrationPage:fillUserInformationOnScreen3A(): started");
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
			// Use dynamic wait for continue button and wait for next page to load
			WebElement continueButton = waitForElementClickableDynamic("continueButtonOnScreen3", 10);
			if (continueButton != null) {
				continueButton.click();
				Log.info("Clicked Continue Button on Screen 3");
				
				// Wait for next page to load completely
				waitForPageLoad(10);
			} else {
				softAssert.fail("Continue button on Screen 3 not found or not clickable");
			}
		} catch (Exception e) {
			softAssert.fail("RegistrationPage:fillUserInformationOnScreen3A() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}
	public void fillOrganisationDetailsOnScreen4(String orgName, String orgSize) {
		Log.info("RegistrationPage:fillOrganisationDetailsOnScreen4(): started");
		try {
			Log.info("Entering Organisation Name");
			clickElement("organizationNameField");
			Log.info("Clicked on Organization Name Field");

			cleartext("organizationNameField");
			Log.info("Cleared text in Organization Name Field");

			writeText("organizationNameField", orgName);
			Log.info("Entered Organisation Name: " + orgName);

			Log.info("Selecting Organisation Industry");
			clickElement("organizationIndustryDropdown");
			Log.info("Clicked on Organization Industry Dropdown");

			clickElement("architectureValueInTheOrganizationDropdown");
			Log.info("Selected Architecture as Organization Industry");

			Log.info("Selecting Organization Size");
			clickElement("organizationSizeDropdown");
			Log.info("Clicked on Organisation Size Dropdown");


			String orgSizeLocator = Object_Repository.getProperty("organizationSizeDropdownValue").replace("{orgSize}", orgSize);
			WebElement orgSizeValue = driver.findElement(By.xpath(orgSizeLocator));
			orgSizeValue.click();
			Log.info("Selected Organisation Size: 1-75");

			Log.info("Selecting Data Storage Region");
			clickElement("dataStorageRegionDropdown");
			Log.info("Clicked on Data Storage Region Dropdown");

			clickElement("australiaOptionInTheDataStorageDropdown");
			Log.info("Selected Data Storage Region: Australia");

			Log.info("Verifying Continue Button Is Present Or Not");
			// Use dynamic wait to verify continue button is available and clickable
			WebElement continueButtonScreen4 = waitForElementClickableDynamic("continueButtonOnScreen4", 10);
			if (continueButtonScreen4 != null) {
				continueButtonScreen4.click();
				Log.info("Continue Button is clicked on Screen 4");
				
				// Wait for next page to load
				waitForPageLoad(10);
			} else {
				softAssert.fail("Continue button on Screen 4 not found or not clickable");
			}
		} catch (Exception e) {
			softAssert.fail("RegistrationPage:fillOrganisationDetailsOnScreen4() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}
	public void fillBillingDetailsOnScreen6(String firstName, String lastName, String address, String city, String state, String country, String zip, String cardNumber, String expiry, String cvv) {
		Log.info("RegistrationPage:fillBillingDetailsOnScreen6(): started");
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
			String countryLocator = Object_Repository.getProperty("countryDropdownValue").replace("{country}", country);
			WebElement countryDropdownValue = driver.findElement(By.xpath(countryLocator));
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
			Log.info("Start Trial Button has been clicked on Screen 6");
		} catch (Exception e) {
			softAssert.fail("RegistrationPage:fillBillingDetailsOnScreen6() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}

}
