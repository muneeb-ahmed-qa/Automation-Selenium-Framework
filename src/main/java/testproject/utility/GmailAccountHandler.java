package testproject.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.AndTerm;
import javax.mail.search.BodyTerm;
import javax.mail.search.ComparisonTerm;
import javax.mail.search.FlagTerm;
import javax.mail.search.FromStringTerm;
import javax.mail.search.OrTerm;
import javax.mail.search.ReceivedDateTerm;
import javax.mail.search.RecipientStringTerm;
import javax.mail.search.SearchTerm;

import org.apache.poi.ss.formula.functions.Today;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.openqa.selenium.JavascriptExecutor;

import org.testng.annotations.Test;
import testproject.tests.BaseDriverTest;

public class GmailAccountHandler extends BaseDriverTest {

	static Session session;

	/***********************************************************************
	 * This method will search gmail inbox for unread email for given filter
	 * criteria and click on the link
	 *
	 * @param firstName
	 * @param email
	 * @throws Exception
	 * @Param Ref
	 **********************************************************************/
	public static void searchUnreadEmailAndClick(String firstName, String email, String gmailSubject, String searchBodyText) throws Exception {
		Log.info("GmailAccountHandler:searchUnreadEmailAndClick()-Start");

		Folder folder = null;
		Message[] searchResults = null;
		boolean blnGmailFound = false;
		String emailSubject = null;
		Date receivedDate = null;
		String rDate = null;
		int iWait = 0;
		Multipart mp = null;
		StringBuilder multipartText = new StringBuilder(); // Use StringBuilder to avoid null issues
		boolean cond1 = false;
		boolean cond2 = false;

		if (store.isConnected()) {
			Calendar cal = Calendar.getInstance();
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

			cal.add(Calendar.HOUR_OF_DAY, -1);

			folder = store.getFolder("Inbox");
			SearchTerm unreadMessage = new FlagTerm(new Flags(Flags.Flag.SEEN), false);
			SearchTerm searchSender = new FromStringTerm("Test Project");
			SearchTerm searchDate = new ReceivedDateTerm(ComparisonTerm.GE, cal.getTime());
			SearchTerm searchReceiver = new RecipientStringTerm(Message.RecipientType.TO, email);
			SearchTerm searchGmailBody1 = new BodyTerm(searchBodyText + " " + firstName);
			SearchTerm searchGmailBody2 = new BodyTerm("Bonjour," + " " + firstName);
			SearchTerm searchGmailBodyORCriteria = new OrTerm(searchGmailBody1, searchGmailBody2);

			SearchTerm searchUnreadAndSender = new AndTerm(searchSender, unreadMessage);
			SearchTerm searchUnreadAndSenderAndBody = new AndTerm(searchGmailBodyORCriteria, searchUnreadAndSender);
			SearchTerm searchUnreadAndSenderAndDate = new AndTerm(searchDate, searchUnreadAndSenderAndBody);
			SearchTerm searchUnreadAndSenderAndDateAndRecipient = new AndTerm(searchUnreadAndSenderAndDate, searchReceiver);

			Log.info("Search Criteria for email is: " + searchUnreadAndSenderAndDateAndRecipient.toString());

			for (iWait = 0; iWait < intWebdriverTotalWaitInSeconds && !blnGmailFound; iWait++) {
				try {
					folder.open(Folder.READ_WRITE);
					Log.info("Total Messages in Inbox: " + folder.getMessageCount());
					searchResults = folder.search(searchUnreadAndSenderAndDateAndRecipient);

					Log.info("Total Unread emails found for the specified search criteria are: " + searchResults.length);

					if (searchResults.length > 0) {
						for (int iEmail = searchResults.length - 1; iEmail >= 0; iEmail--) {
							emailSubject = searchResults[iEmail].getSubject();
							Log.info("Email subject is: " + emailSubject);
							receivedDate = searchResults[iEmail].getReceivedDate();
							rDate = receivedDate.toString();
							Log.info("Email received date: " + rDate);

							cond1 = emailSubject.contains(gmailSubject);
							cond2 = emailSubject.contains(candGmailSubject);

							if (cond2) {
								Log.info("Processing email content for cond2 == true");
								processEmail(searchResults[iEmail]);
								blnGmailFound = true;

								break;
							} else if (cond1 && !emailSubject.startsWith("Reminder")) {
								Log.info("Processing email for gmailSubject and non-reminder email");
								processEmail(searchResults[iEmail]);
								blnGmailFound = true;
								break;
							}
						}
					}
				} catch (MessagingException messagingException) {
					Log.fatal("Error searching or processing emails: " + messagingException.getMessage());
				} finally {
					if (folder != null) {
						try {
							folder.close(true);
						} catch (MessagingException e) {
							e.printStackTrace();
						}
					}
				}
			}

			if (iWait >= intWebdriverTotalWaitInSeconds) {
				Log.fatal("Email not found within the specified criteria.");
				softAssert.fail("Email not found within the specified criteria.");
				softAssert.assertAll();
			}
		}
		Log.info("GmailAccountHandler:searchUnreadEmailAndClick()-End");
	}

	private static void processEmail(Message email) throws Exception {
		Log.info("Processing email with content-type: " + email.getContentType());

		if (email.getContentType().toLowerCase().contains("text/plain") || email.getContentType().toLowerCase().contains("text/html")) {
			Object content = email.getContent();
			Log.info("Email content: " + content.toString());
			Elements links = Jsoup.parse((String) content).select("a[href]");
			clickLinkInEmail(links, email);
		} else if (email.getContentType().toLowerCase().contains("multipart")) {
			Multipart mp = (Multipart) email.getContent();
			StringBuilder emailBody = new StringBuilder();

			for (int j = 0; j < mp.getCount(); j++) {
				BodyPart bodyPart = mp.getBodyPart(j);
				try {
					if (bodyPart.isMimeType("text/html")) {
						emailBody.append(bodyPart.getContent());
						break; // Prioritize HTML content
					} else if (bodyPart.isMimeType("text/plain")) {
						emailBody.append(bodyPart.getContent());
					}
				} catch (Exception e) {
					Log.warn("Error reading body part: " + e.getMessage());
				}
			}

			Log.info("Extracted email content: " + emailBody);
			Elements links = Jsoup.parse(emailBody.toString()).select("a[href]");
			clickLinkInEmail(links, email);
		} else {
			Log.warn("Unsupported email content-type: " + email.getContentType());
		}
	}


	private static void clickLinkInEmail(Elements links, Message email) throws Exception {
		for (Element link : links) {
			String url = link.attr("abs:href"); // Automatically resolves absolute URLs
			if (url.isEmpty()) {
				url = link.attr("href"); // Fallback for relative URLs
			}

			// Log the child node or text content of the link for debugging
			String linkText = link.text(); // Text of the link
			Log.info("Found link: " + url + " with text: " + linkText);

			// Check for the specific child node text: "Log me into Test Project"
			if (linkText.equalsIgnoreCase("Log me into Test Project") || linkText.equalsIgnoreCase("Join now") || linkText.equalsIgnoreCase("Verify email address")) {
				Log.info("Clicking on link: " + url);
				email.setFlag(Flags.Flag.SEEN, true); // Mark email as read
				switchToNewWindow();
				driver.get(url); // Navigate to the link
				break; // Exit after clicking the first valid link
			}
			// Check for the specific child node text: "Decline Exit Request"
			if (linkText.equalsIgnoreCase("Complete exit")) {
				Log.info("Clicking on link: " + url);
				email.setFlag(Flags.Flag.SEEN, true); // Mark email as read
				switchToNewWindow();
				driver.get(url); // Navigate to the link
				break; // Exit after clicking the first valid link
			}
			if (linkText.equalsIgnoreCase("Verify")) {
				Log.info("Clicking on link: " + url);
				email.setFlag(Flags.Flag.SEEN, true); // Mark email as read
				switchToNewWindow();
				driver.get(url); // Navigate to the link
				break; // Exit after clicking the first valid link
			}
		}
	}

	/***********************************************************************
	 *
	 * Mehtod to switch window on alumni link tab
	 *
	 **********************************************************************/
	public static void switchToNewWindow() throws Exception{

		try {
		boolean newWindowAlreadyExist =	false;

		ArrayList<String> handles= new ArrayList<String> (driver.getWindowHandles());

		for(int i=0;i<handles.size();i++){

			driver.switchTo().window(handles.get(i));
			if(driver.getTitle().isEmpty()){

				newWindowAlreadyExist = true;
				break;
			}
		}

		if(newWindowAlreadyExist == false){

			String newWindow = "window.open('about:blank','_blank');";

			((JavascriptExecutor)driver).executeScript(newWindow);

			ArrayList<String> windowTab= new ArrayList<String> (driver.getWindowHandles());
			driver.switchTo().window(windowTab.get(handles.size()));
		}
		}catch (Exception e) {
			softAssert.fail("GmailAccountHandler::switchToNewWindow() failed " + e.getMessage());
			softAssert.assertAll();
		}
	}

	/***********************************************************************
	 * Method to email the suite report
	 *
	 * @throws AddressException
	 * @throws MessagingException
	 **********************************************************************/
	public static void emailTestReports() throws AddressException, MessagingException {

		Log.info("GmailAccountHandler:emailReportsToSlack()-Start");
		Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(gmailUserName, gmailUserPassword);
                    }
                });
		Message message = new MimeMessage(session);
		message.setFrom(new InternetAddress(gmailUserName));
		message.setRecipients(Message.RecipientType.TO,
		    InternetAddress.parse("test.automation@testproject.com"));
		message.setSubject(slack_Report_Subject);

		BodyPart messageBody = new MimeBodyPart();

		messageBody.setText("Hi," +
                "This is a Test email for Automation Test Script!");


		MimeBodyPart attachmentBody = new MimeBodyPart();

		String filePath = System.getProperty("user.dir") + "/reports/" + automation_Report_File;
		DataSource source = new FileDataSource(filePath);
		attachmentBody.setDataHandler(new DataHandler(source));
		attachmentBody.setFileName(new File(filePath).getName());


		//5) create Multipart object and add MimeBodyPart objects to this object
		Multipart multipart = new MimeMultipart();
		multipart.addBodyPart(messageBody);
		multipart.addBodyPart(attachmentBody);

		//6) set the multiplart object to the message object
		message.setContent(multipart );
		Transport.send(message);

		Log.info("GmailAccountHandler:emailReportsToSlack()-Email sent successfully");


	}
	/***********************************************************************
	 * Method to login to gmail account
	 *
	 * @param gmailUserName
	 * @param gmailUserPassword
	 **********************************************************************/
	public static void loginGmailAccount(String gmailUserName, String gmailUserPassword) {
		Log.info("GmailAccountHandler:loginGmailAccount()-Start");
		Folder folderUnread = null;
		Message[] unreadsearchResults = null;

		try {

			Properties props = new Properties();
			// create the properties for the Session
			props.setProperty("mail.imap.ssl.enable", "true");
			props.setProperty("mail.store.protocol", "imaps");
			props.setProperty("mail.imap.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
			props.setProperty("mail.imap.socketFactory.fallback", "false");
			session = Session.getInstance(props, null);
			store = session.getStore("imaps");
			try {

				store.connect("imap.gmail.com", gmailUserName, gmailUserPassword);
				Log.info(" Gmail account connected...");

			} catch (MessagingException messagingException) {
				store.connect("imap.gmail.com", gmailUserName, gmailUserPassword);
				Log.info(" Gmail account connected...2nd attempt");

			}

		} catch (MessagingException messagingException) {
			messagingException.printStackTrace();
		}

		if (store.isConnected()) {
			Log.info("GmailAccountHandler:Gmail account-Ready for search email");
			try {
				folderUnread = store.getFolder("Inbox");
				folderUnread.open(Folder.READ_WRITE);
				SearchTerm unreadMsg = new FlagTerm(new Flags(Flags.Flag.SEEN), false);
				unreadsearchResults = folderUnread.search(unreadMsg);
				Log.info("GmailAccountHandler:Total unread emails after login- "+unreadsearchResults.length);

			} catch (MessagingException e) {

				e.printStackTrace();
			}
		}

		Log.info("GmailAccountHandler:loginGmailAccount()-End");
	}

	public static String getMultipartText(Part p) throws MessagingException, IOException {

        if (p.isMimeType("text/*")) {
            String s = (String)p.getContent();
            return s;
         }

        if (p.isMimeType("multipart/alternative")) {
        	// prefer html text over plain text
            Multipart mp = (Multipart)p.getContent();
            String text = null;
            for (int i = 0; i < mp.getCount(); i++) {
                Part bp = mp.getBodyPart(i);
                if (bp.isMimeType("text/plain")) {
                   if (text == null)
                      text = getMultipartText(bp);
                      continue;
                } else if (bp.isMimeType("text/html")) {
                           String s = getMultipartText(bp);
                           if (s != null)
                              return s;
               } else {
                      return getMultipartText(bp);
                 }
           }
           return text;
        } else if (p.isMimeType("multipart/*")) {
                  Multipart mp = (Multipart)p.getContent();
                  for (int i = 0; i < mp.getCount(); i++) {
                     String s = getMultipartText(mp.getBodyPart(i));
                     if (s != null)
                     return s;
                  }
                }

           return null;
}
	/***********************************************************************
	 * This method is to verify reference email generated after a reference check
	 * @param candidateFirstName
	 * @param candidateEmail1
	 * @param candGmailSubject
	 * @throws Exception
	 **********************************************************************/
	@Test
	public static void verifyReferenceEmail(String candidateFirstName, String candidateEmail1, String candGmailSubject, String searchBodyText) throws Exception {
		Log.info("GmailAccountHandler:verifyReferenceEmail()-Start");

		Folder folder = null;

		Message[] searchResults = null;
		boolean blnGmailFound = false;
		String emailSubject = null;
		Date receivedDate = null;
		String rDate = null;
		int iWait = 0;
		Multipart mp = null;
		String multipartText = null;
		boolean cond1 = false;

		if (store.isConnected()) {

			Calendar cal = Calendar.getInstance();

			cal.add(Calendar.DATE,0);

			folder = store.getFolder("Inbox");

			SearchTerm unreadMessage = new FlagTerm(new Flags(Flags.Flag.SEEN), false);
			SearchTerm searchSender = new FromStringTerm("Test Project");

			SearchTerm searchReciever = new RecipientStringTerm(Message.RecipientType.TO,candidateEmail1);
			SearchTerm searchGmailbody1 = new BodyTerm(searchBodyText + " " + candidateFirstName);
			SearchTerm searchGmailbody2 = new BodyTerm("Dear," + " " + candidateFirstName);
			SearchTerm searchGmailbodyORCriteria = new OrTerm(searchGmailbody1, searchGmailbody2);

			SearchTerm searchUnreadAndSender = new AndTerm(searchSender, unreadMessage);
			SearchTerm searchUnreadAndSenderAndBody = new AndTerm(searchGmailbodyORCriteria, searchUnreadAndSender);
			SearchTerm searchUnreadAndSenderAndDateAndRecipient = new AndTerm(searchUnreadAndSenderAndBody,
					searchReciever);
			Log.info("Search Criteria for email is:"+searchUnreadAndSenderAndDateAndRecipient.toString());

			for (iWait = 0; iWait < intWebdriverTotalWaitInSeconds &&!cond1; iWait++) {
				try {
					folder.open(Folder.READ_WRITE);
					searchResults = folder.search(searchUnreadAndSenderAndDateAndRecipient);

					Log.info("Total Unread emails found for the specified search criteria are: " + searchResults.length);

					if (searchResults.length > 0) {
						for (int iEmail = searchResults.length - 1; iEmail >= 0; iEmail--) {
							emailSubject = searchResults[iEmail].getSubject();
							System.out.println("Email subject is " + emailSubject);
							receivedDate = searchResults[iEmail].getReceivedDate();
							rDate = receivedDate.toString();
							System.out.println(receivedDate);
							System.out.println("Email received date" + rDate);
							 cond1 = emailSubject.contains(candGmailSubject);

							System.out.println("Email Subject: " + cond1);


							if (emailSubject.contains(candGmailSubject)) {
								System.out.println("Received the Reference request email");
								Log.info("GmailAccountHandler:verifyReferenceEmail() email content-type is: " + searchResults[iEmail].getContentType());
							}
						}}
				} catch (MessagingException messagingException) {
					Log.fatal("GmailAccountHandler:verifyReferenceEmail() function failed as unread email with the specified subject "
							+ candGmailSubject + " and name- " + candidateFirstName
							+ " and Email -"+ candidateEmail1+ " was NOT found or clicked successfully");

				} finally {
					if (folder != null) {
						try {
							folder.close(true);
						} catch (MessagingException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}

				}

			}
			if (iWait >= intWebdriverTotalWaitInSeconds) {
				Log.fatal(" GmailAccountHandler:verifyReferenceEmail() function failed as unread email with the specified subject "
						+ candGmailSubject + " and name- " + candidateFirstName
						+ " and Email -"+ candidateEmail1+ " was NOT found");
				softAssert.fail("GmailAccountHandler:verifyReferenceEmail() function failed as unread email with the specified subject "
						+ candGmailSubject + " and name- " + candidateFirstName
						+ " and Email -"+ candidateEmail1+ " was NOT found");
				softAssert.assertAll();


			}


		}
		Log.info("GmailAccountHandler:verifyReferenceEmail()-End");

	}

	/***********************************************************************
	 * Method to move unread messages the custom folder
	 *
	 * @throws AddressException
	 * @throws MessagingException
	 **********************************************************************/
	public static void moveMessagesToAnotherFolder() throws AddressException, MessagingException {
		Folder inboxFolder = null;
		Message[] msgs = null;

		try {

			Properties props = new Properties();
			// create the properties for the Session
			props.setProperty("mail.imap.ssl.enable", "true");
			props.setProperty("mail.store.protocol", "imaps");
			props.setProperty("mail.imap.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
			props.setProperty("mail.imap.socketFactory.fallback", "false");
			session = Session.getInstance(props, null);
			store = session.getStore("imaps");
			try {

				store.connect("imap.gmail.com", gmailUserName, gmailUserPassword);
				Log.info(" Gmail account connected...");

			} catch (MessagingException messagingException) {
				store.connect("imap.gmail.com", gmailUserName, gmailUserPassword);
				Log.info(" Gmail account connected...2nd attempt");

			}

		} catch (MessagingException messagingException) {
			messagingException.printStackTrace();
		}

		if (store.isConnected()) {
			Log.info("GmailAccountHandler:moveMessagesToAnotherFolder() start");
			try {
				inboxFolder = store.getFolder("Inbox");
				inboxFolder.open(Folder.READ_WRITE);
				SearchTerm readMsg = new FlagTerm(new Flags(Flags.Flag.SEEN), false);
				msgs = inboxFolder.search(readMsg);

				// Open destination folder, create if reqd
			      Folder dfolder = store.getFolder("Historical-Requests");
			      if (!dfolder.exists())
			        dfolder.create(Folder.HOLDS_MESSAGES);

			      if (msgs.length != 0) {
			    	  inboxFolder.copyMessages(msgs, dfolder);
			    	  inboxFolder.setFlags(msgs, new Flags(Flags.Flag.DELETED), true);

			          // Dump out the Flags of the moved messages, to insure that
			          // all got deleted
			          for (int i = 0; i < msgs.length; i++) {
			            if (!msgs[i].isSet(Flags.Flag.DELETED))
			              System.out.println("Message # " + msgs[i] + " not deleted");
			          }
			        }

			        // Close folders and store
			        inboxFolder.close(true);


			} catch (MessagingException e) {

				e.printStackTrace();
			}
		}

	}

}
