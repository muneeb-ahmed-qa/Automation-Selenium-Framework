package testproject.utility;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import testproject.tests.BaseDriverTest;

public class CommonUtil extends BaseDriverTest {

	/**
	 * @return
	 */
	public static String GetCurrentTimeStamp() {
		SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss");
		Date now = new Date();
		String strDate = sdfDate.format(now);
		return strDate;
	}

	

	/***********************************************************************
	 * This method will generate appenders for alumni and manager emails
	 * @param originalEmail
	 * @param category
	 * @return
	 **********************************************************************/
	public static String generateEmailAddress(String originalEmail,String category) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		int dayOfMonth = cal.get(Calendar.DAY_OF_MONTH);
		String month = cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.ENGLISH);

		String timestamp = String.valueOf(System.currentTimeMillis());
		String numberSuffix = timestamp.substring(timestamp.length() - 5, timestamp.length() - 1);

		String emailAppender = String.valueOf(dayOfMonth) + month.substring(0, 3) + numberSuffix + category;

		String[] exiteeGmailID = originalEmail.split("@");
		
		return exiteeGmailID[0] + "+" +emailAppender;
	}

	public static String generateMobileNumber() {
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		int dayMonth = cal.get(Calendar.DAY_OF_MONTH);
		
		int dayWeek = cal.get(Calendar.DAY_OF_WEEK);
		
		String timestamp = String.valueOf(System.currentTimeMillis());
		String numberSuffix = timestamp.substring(timestamp.length() - 6, timestamp.length() - 1);
		
		return dayMonth + numberSuffix + dayWeek;
		
	}
	
	public static void readCSVFile(String filePath) throws FileNotFoundException, IOException{
		int lineCount = 0;
                try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
					String line = br.readLine();
					
					
					while ((line = br.readLine()) != null && !line.isEmpty()) 
					{ 
						lineCount++;
						if(lineCount >= 6) {
							String[] fields = line.split(",");
							System.out.println(fields[2]+"---"+ fields[0]);
							submitPulseMap.put(fields[2], fields[0]);
						}
						}
					br.close();	
				}
				
    }
	
    public static void main(String... args) throws Exception {
    	
        System.out.println("Encrypted String:" );

        CommonUtil.readCSVFile(System.getProperty("user.dir") + "/TestData/bulkuploadpulse.csv");
    }
}
