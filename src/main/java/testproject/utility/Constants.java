package testproject.utility;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.mail.Store;

import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

public class Constants {
	public static Properties Object_Repository = null;
	
	public static String 	employerUserName=null;
	public static String	employerPassword=null;
	
	public static String browserName = null;
	public static String continueButton = null;
	public static String submitButton	= null;
	
	public static String logoutLink = null;
	
	public static String accountDropdownLink = null;
	
	public static String loginPageText = null;
	
	public static String testprojectURL= "https://login.dev.testproject.com";
	
	public static String envName= "DEV";
	
	public static String apiEndpoint = null;
	
	public static String authHost = null;
	
	public static String company_Uuid = null;
	
	public static WebDriver driver=null;
	
//	public static String authOmniEndpoint = null;
	
	public static String authOmniEndpoint = "https://auth.dev.testproject.io";
	
	public static String apiUserName = null;
	public static String apiPassword = null;
	
	public static String testDataSheetName = "TestSuite.xlsx";
	
	public static String testSuiteSetupList = "TestSuite_Setup.xlsx";
	public static Store store = null;
	
	public static String gmailUserName = null;
	
	public static String gmailUserPassword = null;

	public static String appPassword = null;
	
	public static String exitee_Email = null;
	
	public static String exitee_FirstName = null;
	
	public static String exitee_LastName = null;
	
	public static ExcelUtil testSuiteListFromExcel = null;
	
	public static ExcelUtil testCaseList = null;
	
	public static String testCaseName = null;
	
	public static Map<String, String>  testDataProvider=new HashMap<String,String>();
	
	public static int testSuiteRowNumber = 0;
	
	public static int testEnvColNumber = 0;
	
	public static int testBrowserColNumber = 0;
	
	public static String runFlagColumnName = "RunFlag";
	
	public static String testSuitesListSheetName ="TestSuitesList";
	public static String testCasesListName = "TestCasesList";
	
	public static String exiteeFlowPageTitle = "employment history";
	
	public static String slack_Channel_Email= null;
	
	public static String slack_Report_Subject = "[Test automation] report";
	
	public static String automation_Report_File = "Test-Automaton-Report.html";
	
	public static boolean testSuiteSkipFlag = false;
	
	public static long token_Generated_Time_Minutes = 0;
	public static int token_Expiry = 840000;
	public static String apiAccessToken = null;
	public static SoftAssert softAssert=new SoftAssert();
	
	public static String exiteeGmailSubject = "Complete your";
	
	public static String mgrEmailSubject = "Exit verification";
	
	public static String searchGmailbody = "Hi";
	
	public static String NO_EMAIL_EXCEPTION="NO EMAIL";
	
	public static boolean isEmployerSessionExists = false;
	//*************************************TimeOut variables**************************************************
	public static int intLongWaitTime=15000;
	
	public static int intWebdriverTotalWaitInSeconds=30;
	public static int intShortWaitTime_Seconds=3000;
	public static int intShortestWaitTime_Seconds=3;

	public static String candGmailSubject = "Pre-employment reference";

	public static String signUpGmailSubject = "Start your Test Project trial";

	public static String pulseDeclineHeader = "You have declined to provide your feedback";

	public static String candidateEmail1 = null;

	public static String candidateFirstName = "Candidate";

	public static String gmailBodyRef = "Welcome";

	public static String gmailBodyCand = "Dear";
	public static String pulseGmailSubject = "Your opinion is important to ";
	
	public static String pulseGmailbody = "Hi";
	public static String participant_FirstName = null;
	
	public static String pulse_thankYou = "Thank you.";
	public static String File_Name = "bulkuploadpulse.csv";
	
	public static Map<String, String>  submitPulseMap=new HashMap<String,String>();
	public static Map<String, String>  declinePulseMap=new HashMap<String,String>();

	public static String pulse_status = "In progress";
	
	public static String refereeEmail1 = null;
	public static String refereeEmail2 = null;
	public static String refereeFirstName = "Refereeone";
	
	public static String refereeGmailSubject = "Employment reference request";
	public static String refereeEmailLink = "Log me into Test Project";

	public static String ownerUserEmail = null;
	public static String SurveyName=null;

	public static String logInUserEmail = null;
	public static Boolean trustEnabled = false;

	public static String signupemail = "test.automation+sel2@testproject.com";


	public static String OwnerEmail= null;
}
