
package testproject.tests;

import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;
import testproject.utility.CommonUtil;
import testproject.utility.Constants;
import testproject.utility.EncryptionUtil;
import testproject.utility.ExcelUtil;
import testproject.utility.EmailAccountHandler;

/**
 * BaseDriverTest class providing the foundation for all test classes in the
 * automation framework. This class handles test suite setup, browser initialization,
 * test data management, and common test utilities.
 * 
 * Features:
 * - Browser initialization and management
 * - Test data retrieval from Excel files
 * - Environment configuration setup
 * - Test execution control based on run flags
 * - Common test utilities and helpers
 * 
 * @author Muneeb Ahmed - https://www.linkedin.com/in/muneeb-ahmed-0123
 * @version 1.0
 * @since 2024
 */
public class BaseDriverTest extends Constants {

	protected WebDriverWait wait = null;

	public WebDriver getDriver() {
		return driver;
	}

	/***********************************************************************
	 * This method will be executed before test suite to initialize configs, load
	 * browsers instances and skip test suite/test case based on run flag('Y'-> Run,
	 * Skip otherwise)
	 *
	 * @param testPassword
	 * @param emailPassword
	 * @param testSuiteName
	 * @throws Exception
	 **********************************************************************/
	@Parameters({ "appPassword", "emailPassword", "suiteName", "encryptionKey","testOrgName"})
	@BeforeSuite
	public void suiteSetup(String testPassword, String emailPassword, String testSuiteName, String encryptionKey, String testOrgName) throws Exception {
		System.out.println("BaseDriverTest:suiteSetup() initiated");

		initializeConfigs();

		// Read Environment and Browser header column numbers
		if (testSuiteRowNumber == 0) {

			testEnvColNumber = testSuiteListFromExcel.fetchColumnNumber("Environment", testSuitesListSheetName);
			testBrowserColNumber = testSuiteListFromExcel.fetchColumnNumber("Browser", testSuitesListSheetName);

		}
		// Read Test Suite row number
		testSuiteRowNumber = testSuiteListFromExcel.getRowNumForTestSuite(testSuiteName, testSuitesListSheetName);

		if (testSuiteRowNumber == 0) {
			softAssert.fail(testSuiteName + " was NOT found in test suite excel sheet");
			throw new SkipException(testSuiteName + " was NOT found in test suite excel sheet. Execution skipped.");
		}

		if (!"Y".equalsIgnoreCase(
				testSuiteListFromExcel.retrieveToRunFlag(testSuitesListSheetName, runFlagColumnName, testSuiteName))) {
			testSuiteSkipFlag = true;
			throw new SkipException("Suite's RunFlag is 'N' Or Blank. So Skipping Execution completely.");
		}
		System.out.println("BaseDriverTest:suiteSetup() Test suite excel was read successfully and found testSuite- "
				+ testSuiteName);
		browserName = testSuiteListFromExcel.getCellData(testSuiteRowNumber, testBrowserColNumber);
		envName = testSuiteListFromExcel.getCellData(testSuiteRowNumber, testEnvColNumber);

		// Read environment details sheet data
		testSuiteListFromExcel.fetchEnvDetails("Env-Details");

		// Object to read test data specific to TestSuite
		testCaseList = new ExcelUtil(System.getProperty("user.dir") + "/TestData/" + testSuiteName + "_Data.xlsx");

		// Configure log file for log reporting
		String logfileName = System.getProperty("user.dir") + "/logs/" + testSuiteName + "_"
				+ CommonUtil.GetCurrentTimeStamp().replace(":", "-").replace(".", "_");

		System.setProperty("logfilename", logfileName);


		if (testPassword == null || testPassword.isEmpty()) {
			softAssert.fail("BaseDriverTest:suiteSetup() AppPassword is empty");

		}
		if (emailPassword == null || emailPassword.isEmpty()) {
			softAssert.fail("BaseDriverTest:suiteSetup() AppEmailPassword is empty");

		}
		if (encryptionKey == null || encryptionKey.isEmpty()) {
			softAssert.fail("BaseDriverTest:suiteSetup() EncryptionKey is empty");

		}

		userPassword = new EncryptionUtil(encryptionKey).decrypt(testPassword != null ? testPassword.trim() : "");
		apiPassword = userPassword;
		emailUserPassword = new EncryptionUtil(encryptionKey).decrypt(emailPassword != null ? emailPassword.trim() : "");
		Constants.testOrgName = testOrgName;

		// Initialise and load web browsers
		loadBrowsers();
	}

	/***********************************************************************
	 * This method will initialize and load browser instance
	 **********************************************************************/
	public void loadBrowsers() {

		if (browserName != null && browserName.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();

			ChromeOptions chromeOptions = new ChromeOptions();
			HashMap<String, Object> browserPreferences = new HashMap<String, Object>();
			browserPreferences.put("profile.default_content_settings.popups", 0);
//			chromeOptions.addArguments("start-fullscreen");
			chromeOptions.setExperimentalOption("prefs", browserPreferences);

			driver = new ChromeDriver(chromeOptions);
		} else if (browserName.equalsIgnoreCase("Mozilla")) {

			WebDriverManager.firefoxdriver().setup();

			FirefoxProfile profile = new FirefoxProfile();
			profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf;");
			profile.setPreference("browser.download.manager.showWhenStarting", false);
			profile.setPreference("pdfjs.disabled", true);

			driver = new FirefoxDriver(new FirefoxOptions().setProfile(profile));
		} else if (browserName.equalsIgnoreCase("Headless")) {
			WebDriverManager.chromedriver().setup();

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless");
			options.addArguments("--disable-gpu");
			options.addArguments("--window-size=1580,1280");
			driver = new ChromeDriver(options);
		}
		driver.manage().window().maximize();

	}

	public void initializeConfigs() throws Exception {

		String testSetupFile = System.getProperty("user.dir") + "/TestData/" + testSuiteSetupList;

		try {
			testSuiteListFromExcel = new ExcelUtil(testSetupFile);
		} catch (Exception e) {
			throw new Exception("Test suite setup file " + testSetupFile + " was NOT loaded successfully.");
		}
		FileInputStream fileIO;

		try {
			Object_Repository = new Properties();
			fileIO = new FileInputStream(System.getProperty("user.dir") + "/config/ObjectRepository.properties");
			Object_Repository.load(fileIO);
		} catch (Exception e) {
			throw new Exception("OR.properties file not loaded correctly");
		}

	}

	/***********************************************************************
	 * This function will switch to the first open tab in window
	 **********************************************************************/
	public WebDriver switchTo1stTab() {
		return driver.switchTo().window(driver.getWindowHandles().iterator().next());
	}


	/***********************************************************************
	 * This data provide method for test cases
	 *
	 * @return
	 **********************************************************************/
	@DataProvider
	public Object[][] retrieveTestData(Method method) {
		testCaseName = method.getName();
		if(!testSuiteSkipFlag) {

			if (!"Y".equalsIgnoreCase(testCaseList.retrieveToRunFlag(testCasesListName, runFlagColumnName, testCaseName))) {
				throw new SkipException("RunFlag for the TC- " + testCaseName
						+ " is 'N' or blank. SO skipping the execution of " + testCaseName);
			}

			return testCaseList.retrieveTestDataFromSheet(testCaseName);
		} else
			return new Object[0][0];

	}

	/***********************************************************************
	 * This method will be executed after each test suite To email Reports and close
	 * all of the browser instances controlled by the test suites
	 *
	 **********************************************************************/

	@AfterSuite
	public void afterSuite() {
		try {
			EmailAccountHandler.moveMessagesToAnotherFolder();
			EmailAccountHandler.emailTestReports();

		} catch (Exception e) {

			e.printStackTrace();
		}

		isUserSessionExists =false;
		driver.quit();
	}

}
