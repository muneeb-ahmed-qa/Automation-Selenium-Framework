package testproject.utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import testproject.tests.BaseDriverTest;

public class ExcelUtil extends BaseDriverTest {

	public FileInputStream inputstream;
	public FileOutputStream outputstream;
	public XSSFWorkbook workbook;
	public static XSSFSheet sheet;

	public ExcelUtil(String excelFile) throws Exception {
		try {
			inputstream = new FileInputStream(excelFile);
			workbook = new XSSFWorkbook(inputstream);
			sheet = workbook.getSheetAt(0);
		} catch (Exception e) {
			throw new Exception("Sheet number 1 at file location  is NOT found");
		}
	}

	/***********************************************************************
	 * Method to retrieves number of columns from excel sheet name
	 * 
	 * @param wSheet
	 * @return
	 **********************************************************************/
	public int retrieveNoOfCols(String wSheet) {
		int sheetIndex = workbook.getSheetIndex(wSheet);
		if (sheetIndex == -1) {
			softAssert.fail("ExcelUtil:retrieveNoOfCols() failed for sheet name "+wSheet);
			return 0;
		} else {
			sheet = workbook.getSheetAt(sheetIndex);
			int colCount = sheet.getRow(0).getLastCellNum();
			return colCount;
		}
	}

	/***********************************************************************
	 * Retrieves column number for the given name and excel sheet
	 * 
	 * @param colName
	 * @param strSheetName
	 * @return
	 * @throws Exception
	 **********************************************************************/
	public int fetchColumnNumber(String colName, String sheetName) throws Exception {
		int colNum = retrieveNoOfCols(sheetName);
		int colNumber = -1;

		XSSFRow suiteRow = sheet.getRow(0);
		for (int i = 0; i < colNum; i++) {
			if (suiteRow.getCell(i).getStringCellValue().equals(colName.trim())) {
				colNumber = i;
				break;
			}
		}
		if (colNumber == -1) {
			softAssert.fail("ExcelUtil:fetchColumnNumber() "+ colName+ " is not found in sheet name - "+testSuitesListSheetName);
			throw new Exception(colName + " is not found in sheet name - " + testDataSheetName);
		}
		return colNumber;
	}

	/***********************************************************************
	 * Method retrieves number Of rows from the given excel sheet
	 * 
	 * @param wSheet
	 * @return
	 **********************************************************************/
	public int retrieveNumOfRows(String wSheet) {
		int sheetIndex = workbook.getSheetIndex(wSheet);
		if (sheetIndex == -1) {
			  softAssert.fail("ExcelUtil:retrieveNumOfRows() failed for sheet name "+wSheet);
			return 0;
		} else {
			int rowCount = workbook.getSheet(wSheet).getLastRowNum();
			return rowCount;
		}
	}

	/***********************************************************************
	 * Method to fetch env details for the  test suite
	 * 
	 * @param wSheet
	 * @throws Exception
	 **********************************************************************/
	public void fetchEnvDetails(String wSheet) throws Exception {
		try {
			int jRow;
			int rowCount = retrieveNumOfRows(wSheet);
			jRow = fetchColumnNumber("Environment", "Env-Details");
			for (int iRow = 0; iRow < rowCount; iRow++) {
				if (sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue().equals(envName)) {
					jRow = fetchColumnNumber("Employer_URL", "Env-Details");
					testprojectURL = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (testprojectURL.isEmpty()) {
  						softAssert.fail("Employer_URL in Env_Details page is empty");
						Log.error("Environment in Env_Details page is empty.Hence Test Suite Failed");
						throw new Exception("Environment in Env_Details page is empty");
					}
					jRow = fetchColumnNumber("Employer_UserName", "Env-Details");
					employerUserName = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (employerUserName.isEmpty()) {
  						softAssert.fail("Employer_UserName in Env_Details page is empty");
						Log.error("Employer_UserName in Env_Details page is empty.Hence Test Suite Failed");
						throw new Exception("Employer_UserName in Env_Details page is empty");
					}


					jRow = fetchColumnNumber("API_Endpoint", "Env-Details");
					apiEndpoint = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (apiEndpoint.isEmpty()) {
						softAssert.fail("API_Endpoint in Env-Details page is empty");
						Log.error("API_Endpoint in Env_Details page is empty.Hence Test Suite Failed");
						throw new Exception("API_Endpoint in Env_Details is empty");
					}

					jRow = fetchColumnNumber("Auth_Host", "Env-Details");
					authHost = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (authHost.isEmpty()) {
						softAssert.fail("Auth_Host in Env-Details page is empty");
						Log.error("Auth_Host in Env_Details page is empty.Hence Test Suite Failed");
						throw new Exception("Auth_Host in Env_Details is empty");
					}

					jRow = fetchColumnNumber("API_UserName", "Env-Details");
					apiUserName = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (apiUserName.isEmpty()) {
						softAssert.fail("strEmployerPassword in Login_Credentials page is empty");
						Log.error("API_UserName in Env_Details page is empty.Hence Test Suite Failed");
						throw new Exception("API_UserName in Env_Details is empty");
					}
					jRow = fetchColumnNumber("Gmail_UserName", "Env-Details");
					gmailUserName = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (gmailUserName.isEmpty()) {
						softAssert.fail("Gmail_UserName in Env-Details page is empty");
						Log.error("Gmail_UserName in Env_Details page is empty. Hence Test Suite Failed");
						throw new Exception("Gmail_UserName in Env_Details is empty");
					}

					jRow = fetchColumnNumber("Company_Uuid", "Env-Details");
					company_Uuid = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (company_Uuid.isEmpty()) {
						softAssert.fail("Slack_Channel in Env-Details page is empty");
						Log.error("Company_Uuid in Env_Details page is empty. Hence Test Suite Failed");
						throw new Exception("Company_Uuid in Env_Details is empty");
					}
					jRow = fetchColumnNumber("Slack_Channel", "Env-Details");
					slack_Channel_Email = sheet.getRow(iRow + 1).getCell(jRow).getStringCellValue();
					if (slack_Channel_Email.isEmpty()) {
						softAssert.fail("Slack_Channel in Env-Details page is empty");
						Log.error("slack_Channel_Email in Env_Details page is empty. Hence Test Suite Failed");
						throw new Exception("slack_Channel_Email in Env_Details is empty");
					}
					break;
				}
			}
		} catch (Exception e) {
			Log.error("Environment details were NOT fetched correctly");
			throw new Exception("Environment details were NOT fetched correctly");
		}
		Log.info("Environment details were fetched correctly");
	}

	/***********************************************************************
	 * Method to fetch test data from excel sheet
	 * 
	 * @param wSheet
	 * @return
	 **********************************************************************/
	public Object[][] retrieveTestDataFromSheet(String wSheet) {

		int rowCount = this.retrieveNumOfRows(wSheet);
		int columnCount = this.retrieveNoOfCols(wSheet);
		Map<String, String> testData = null;
		Object data[][] = new Object[rowCount][1];
		for (int iRow = 0; iRow < rowCount; iRow++) {
			testData = new HashMap<String, String>();
			XSSFRow row = sheet.getRow(iRow + 1);
			for (int jRow = 0; jRow < columnCount - 1; jRow++) {
				XSSFCell cell = row.getCell(jRow);
				if (cell == null) {
					testData.put(sheet.getRow(0).getCell(jRow).getStringCellValue(), "");
				} else if (sheet.getRow(0).getCell(jRow).getStringCellValue().contains("Date")) {
					SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd");
					Date date = row.getCell(jRow).getDateCellValue();
					if (date != null) {
						String reportDate = df.format(date);
						testData.put(sheet.getRow(0).getCell(jRow).getStringCellValue(), reportDate);
					} else {
						testData.put(sheet.getRow(0).getCell(jRow).getStringCellValue(), "");
					}
				} else {
					cell.setCellType(CellType.STRING);
					testData.put(sheet.getRow(0).getCell(jRow).getStringCellValue(),
							row.getCell(jRow).getStringCellValue());
				}
			}
			data[iRow][0] = testData;
		}
		return data;
	}

	/***********************************************************************
	 * Method retrieves row number for the given test suite
	 * 
	 * @param testSuiteName
	 * @param testSuitesListSheetName
	 * @return
	 **********************************************************************/
	public int getRowNumForTestSuite(String testSuiteName, String testSuitesListSheetName) {
		int intRowNumber = 0;
		workbook.getSheetAt(0);

		int totalRowCount = retrieveNumOfRows(testSuitesListSheetName);
		for (int i = 1; i <= totalRowCount; i++) {
			if (sheet.getRow(i).getCell(0).getStringCellValue().equals(testSuiteName)) {
				intRowNumber = i;
				break;
			}
		}
		return intRowNumber;
	}

	/***********************************************************************
	 * Method to fetch test data from the given row and column
	 * 
	 * @param sheetRowNum
	 * @param sheetColNum
	 * @return
	 **********************************************************************/
	public String getCellData(int sheetRowNum, int sheetColNum) {

		String strCellData = "";
		try {
			XSSFCell cell = sheet.getRow(sheetRowNum).getCell(sheetColNum);
			strCellData = cell.getStringCellValue();

		} catch (Exception e) {
			softAssert.fail("ExcelUtil:getCellData() failed for row number " + sheetRowNum + " and column number "
					+ sheetColNum);

		}
		return strCellData;
	}

	/***********************************************************************
	 * Method to convert cell data to string value
	 * 
	 * @param cell
	 * @return
	 **********************************************************************/
	public static String cellToString(XSSFCell cell) {
		
		Object result;
		
		switch (cell.getCellType()) {
		case STRING :
			result = cell.getStringCellValue();
			break;
		case NUMERIC :
			result = cell.getNumericCellValue();
			break;
		default :
			throw new RuntimeException("The cell is Unsupported.");	
		}
	
		
		return result.toString();
	}

	/***********************************************************************
	 * Method to retrieve Run Flag of Test suite/Test case
	 * 
	 * @param sheetName
	 * @param colName
	 * @param rowName
	 * @return
	 **********************************************************************/
	public String retrieveToRunFlag(String sheetName, String colName, String rowName) {

		int sheetIndex = workbook.getSheetIndex(sheetName);
		if (sheetIndex == -1)
			return null;
		else {
			int rowNum = retrieveNumOfRows(sheetName);
			int colNum = retrieveNoOfCols(sheetName);
			int colNumber = -1;
			int rowNumber = -1;
			XSSFRow Suiterow = sheet.getRow(0);
			for (int i = 0; i < colNum; i++) {
				if (Suiterow.getCell(i).getStringCellValue().equals(colName.trim())) {
					colNumber = i;
					break;
				}
			}
			if (colNumber == -1) {
				return "";
			}
			for (int j = 0; j <= rowNum; j++) {
				XSSFRow Suitecol = sheet.getRow(j);
				if (Suitecol.getCell(0).getStringCellValue().equals(rowName.trim())) {
					rowNumber = j;
					break;
				}
			}
			if (rowNumber == -1) {
				return "";
			}
			XSSFRow row = sheet.getRow(rowNumber);
			XSSFCell cell = row.getCell(colNumber);
			if (cell == null) {
				return "";
			}
			String value = cellToString(cell);
			return value;
		}
	}
}
