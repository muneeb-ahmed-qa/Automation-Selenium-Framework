package testproject.utility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import testproject.tests.BaseDriverTest;

public class ExtentReportListener extends BaseDriverTest implements ITestListener {

	private static long endTime;

	private static void setStartTime(long startTime) {
	}

	private static void setEndTime(long endTime) {
		ExtentReportListener.endTime = endTime;
	}

	@Override
	public synchronized void onStart(ITestContext context) {
	}

	@Override
	public synchronized void onFinish(ITestContext context) {
		setStartTime(context.getStartDate().getTime());
		setEndTime(context.getEndDate().getTime());
		ExtentManager.getInstance().flush();
	}

	/***********************************************************************
	 *Listener method for test case start
	 **********************************************************************/
	@Override
	public synchronized void onTestStart(ITestResult result) {
		System.out.println("--------- Executing :- " + getSimpleMethodName(result) + " ---------");
		ExtentTestManager.createTest(result.getName(), result.getMethod().getDescription());
		ExtentTestManager.setCategoryName(getSimpleClassName(result));
	}

	/***********************************************************************
	 * Listener method for passed test cases
	 **********************************************************************/
	@Override
	public synchronized void onTestSuccess(ITestResult result) {
		ExtentTestManager.getTest().assignCategory(getSimpleClassName(result));
		ExtentTestManager.getTest().log(Status.PASS, "Test passed. Organisation Name: "+Constants.test_Org_Name);
		addExtentLabelToTest(result);
		ExtentTestManager.endTest();
	}

	/***********************************************************************
	 *Listener method for failed test cases
	 **********************************************************************/
	@Override
	public synchronized void onTestFailure(ITestResult result) {
		ExtentTestManager.getTest().assignCategory(getSimpleClassName(result));
		ExtentTestManager.getTest().log(Status.FAIL, result.getName() + " Test failed. Organisation Name: "+Constants.test_Org_Name + "\n"+result.getThrowable());

		captureScreenshot(result);
		addExtentLabelToTest(result);
		ExtentTestManager.endTest();
	}

	/***********************************************************************
	 * This method will capture screenshot and save it in defined location
	 * 
	 * @param result
	 **********************************************************************/
	private void captureScreenshot(ITestResult result) {

		try {

			String timeStamp = String.valueOf(System.currentTimeMillis());
			String testMethodName = result.getName().toString().trim();
			String screenShotName = testMethodName + timeStamp + ".png";
			String reportsPath = ExtentManager.REPORT_FILE_PATH + ExtentManager.OUTPUT_FOLDER_SCREENSHOTS
					+ screenShotName;

			File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File targetFile = new File(reportsPath);

			FileUtils.copyFile(source, targetFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/***********************************************************************
	 *Listener method for Skipped test cases
	 **********************************************************************/
	@Override
	public synchronized void onTestSkipped(ITestResult result) {
		ExtentTestManager.getTest().log(Status.SKIP, result.getName() + " Test is Skipped." + result.getThrowable());
		ExtentTestManager.getTest().assignCategory(getSimpleClassName(result));

		addExtentLabelToTest(result);
		ExtentTestManager.endTest();
	}

	@Override
	public synchronized void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	private synchronized String getSimpleClassName(ITestResult result) {
		return result.getMethod().getRealClass().getSimpleName();
	}

	private synchronized String getSimpleMethodName(ITestResult result) {
		return result.getName();
	}

	/***********************************************************************
	 * This method will add labels in generated custom report
	 * @param result
	 **********************************************************************/
	private synchronized void addExtentLabelToTest(ITestResult result) {
		if (result.getStatus() == ITestResult.SUCCESS)
			ExtentTestManager.getTest().pass(MarkupHelper.createLabel("Test Passed", ExtentColor.GREEN));
		else if (result.getStatus() == ITestResult.FAILURE) {
			ExtentTestManager.getTest().fail(MarkupHelper.createLabel("Test Failed", ExtentColor.RED));
		} else
			ExtentTestManager.getTest().skip(MarkupHelper.createLabel("Test Skipped", ExtentColor.ORANGE));
	}

}
