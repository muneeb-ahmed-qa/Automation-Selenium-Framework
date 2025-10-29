package testproject.utility;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.mail.Store;

import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

/**
 * Constants class containing all static variables and configuration values
 * used throughout the test automation framework.
 * 
 * This class centralizes all configuration parameters, making it easy to
 * manage and maintain test environment settings.
 * 
 * @author Muneeb Ahmed - https://www.linkedin.com/in/muneeb-ahmed-0123
 * @version 1.0
 * @since 2024
 */
public class Constants {
	public static Properties Object_Repository = null;

	public static String userUserName = null;
	public static String userPassword = null;

	public static String browserName = null;
	public static String applicationURL = "https://login.dev.testproject.test";
	public static String envName = "dev";
	public static String apiEndpoint = null;
	public static String authHost = null;
	public static String company_Uuid = null;
	public static WebDriver driver = null;
	public static String authEndpoint = "https://auth.dev.testproject.test";
	public static String apiUserName = null;
	public static String apiPassword = null;

	public static String testDataSheetName = "RegistrationFlowTestData.xlsx";
	public static String testSuiteSetupList = "TestSuite_Setup.xlsx";
	public static Store store = null;

	public static String emailUserName = null;
	public static String emailUserPassword = null;
	public static String appPassword = null;

	public static ExcelUtil testSuiteListFromExcel = null;
	public static ExcelUtil testCaseList = null;
	public static String testCaseName = null;
	public static Map<String, String> testDataProvider = new HashMap<String, String>();

	public static int testSuiteRowNumber = 0;
	public static int testEnvColNumber = 0;
	public static int testBrowserColNumber = 0;
	public static String runFlagColumnName = "RunFlag";
	public static String testSuitesListSheetName = "TestSuitesList";
	public static String testCasesListName = "TestCasesList";

	public static String slack_Channel_Email = null;
	public static String slack_Report_Subject = "[Test automation] report";
	public static String automation_Report_File = "Test-Automaton-Report.html";
	public static boolean testSuiteSkipFlag = false;

	public static long token_Generated_Time_Minutes = 0;
	public static int token_Expiry = 840000;
	public static String apiAccessToken = null;
	public static SoftAssert softAssert = new SoftAssert();

	public static boolean isUserSessionExists = false;
	public static int intLongWaitTime = 15000;
	public static int intWebdriverTotalWaitInSeconds = 30;
	public static int intShortWaitTime_Seconds = 3000;
	public static int intShortestWaitTime_Seconds = 3;

	public static String emailSubject = "Test Subject";
	public static String registrationEmailSubject = "Start your trial";
	public static String personEmail = null;
	public static String personFirstName = "Person";
	public static Map<String, String> submitPulseMap = new HashMap<String, String>();

	public static String testOrgName = null;
}
