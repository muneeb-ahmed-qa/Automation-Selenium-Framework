package testproject.pages;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.StaleElementReferenceException;
import java.util.function.Function;

import testproject.utility.Constants;
import testproject.utility.Log;

/**
 * BasePage class providing common Selenium WebDriver operations and utilities
 * for all page object classes in the test automation framework.
 * 
 * This class implements the Page Object Model pattern and provides reusable
 * methods for common web element interactions like clicking, typing, selecting,
 * and waiting for elements.
 * 
 * @author Muneeb Ahmed - https://www.linkedin.com/in/muneeb-ahmed-0123
 * @version 1.0
 * @since 2024
 */
public class BasePage extends Constants {

	public WebDriver driver;
	public WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	}

	/**********************************************************************
	 * Finds element by reading xpath from object repository
	 * 
	 * @param elementKey
	 * @param isObjectRepos
	 * @return
	 *********************************************************************/
	public By findElementByXpath(String elementKey,boolean isObjectRepos) {
		try {
			if(isObjectRepos)
				return By.xpath(Object_Repository.getProperty(elementKey));
			else
				return By.xpath(elementKey);
		} catch (Throwable e) {
			Log.error("Element not found for the key - " + elementKey);
			return null;
		}
	}
	public String YesterdaysDate(){
		Date currentDate = new Date();
		currentDate.setTime(System.currentTimeMillis());
		Date yesterdayDate = new Date(currentDate.getTime() - (1000 * 60 * 60 * 24));
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		String yesterdayDateString = dateFormat.format(yesterdayDate);
		return yesterdayDateString;
	}
	public void cleartext(String elementKey)
	{
		WebElement element = waitElementClickability(elementKey,true);
		element.sendKeys(Keys.chord(Keys.COMMAND,"a", Keys.DELETE));
		element.sendKeys(Keys.chord(Keys.DELETE));

	}
	public void keyboardEnter() throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.delay(300);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.delay(300);
	}
	
	/**********************************************************************
	 * Returns web element by reading xpath from object repository
	 * 
	 * @param elementKey
	 * @param isObjectRepos
	 * @return
	 *********************************************************************/
	public WebElement GetElementByXpath(String elementKey,boolean isObjectRepos) {
		try {
			if(isObjectRepos)
				return driver.findElement(By.xpath(Object_Repository.getProperty(elementKey)));
			else
				return driver.findElement(By.xpath(elementKey));
		} catch (Throwable e) {
			Log.error("Web Element not found for the key - " + elementKey);
			return null;
		}
	}
	
	/**********************************************************************
	 * Click element for given key
	 * 
	 * @param elementKey
	 *********************************************************************/
	public void clickElement(String elementName) {
		try {
			Log.info("Waiting for element to become clickable: " + elementName);
			WebElement element = waitElementClickability(elementName, true);
			if (element != null) {
				element.click();
				Log.info("Successfully clicked: " + elementName);
			} else {
				Log.error("Element not clickable: " + elementName);
				throw new NullPointerException("Element not found: " + elementName);
			}
		} catch (Exception e) {
			Log.error("Error clicking element: " + elementName + ", Error: " + e.getMessage());
			throw e;
		}
	}

	public void jsClickElement(String elementName) {
		try {
			Log.info("Waiting for element to become visible for JS click: " + elementName);
			WebElement element = waitElementClickability(elementName, true);

			if (element != null) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", element);
				Log.info("Successfully clicked (JS): " + elementName);
			} else {
				Log.error("Element not found for JS click: " + elementName);
				throw new NullPointerException("Element not found: " + elementName);
			}
		} catch (Exception e) {
			Log.error("Error clicking element with JS: " + elementName + ", Error: " + e.getMessage());
			throw e;
		}
	}

	/**********************************************************************
	 * Click element and waits until its clickable
	 * 
	 * @param elementKey
	 * @param isObjectRepos
	 *********************************************************************/
	public void clickElement(String elementKey,boolean isObjectRepos) {

		waitElementClickability(elementKey,isObjectRepos).click();

	}

	
	/**********************************************************************
	 * Send keys to the specified text box
	 * 
	 * @param elementKey
	 * @param text
	 *********************************************************************/
	public void writeText(String elementKey, String text) {

		WebElement element = waitElementClickability(elementKey,true);
		element.clear();
		element.sendKeys(text);
	}

	
	/**********************************************************************
	 * Read text for the given element
	 * 
	 * @param elementKey
	 * @return
	 *********************************************************************/
	public String readText(String elementKey) {
		return waitElementVisibility(elementKey).getText();
	}

	
	/**********************************************************************
	 * Wait for the element visibility
	 * 
	 * @param elementKey
	 * @return
	 *********************************************************************/
	public WebElement waitElementVisibility(String elementKey) {
		By by = findElementByXpath(elementKey,true);
		try {

			return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			Log.error(" Error- Visibility of the element: " + elementKey);
			e.printStackTrace();
		}
		return null;
	}

	/**********************************************************************
	 *Wait until element is clickable
	 * 
	 * @param elementKey
	 * @param isObjectRepos
	 * @return
	 *********************************************************************/
	

	public WebElement waitElementClickability(String elementKey,boolean isObjectRepos) {
		By by = findElementByXpath(elementKey, isObjectRepos);
		try {
			return wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			Log.error(" Error- Finding the clickable element: " + elementKey);
			e.printStackTrace();
		}
		return null;
	}

	/**********************************************************************
	 * Dynamic wait for element with custom timeout and polling interval
	 * 
	 * @param elementKey
	 * @param timeoutSeconds
	 * @param pollingIntervalMillis
	 * @return
	 *********************************************************************/
	public WebElement waitForElementDynamic(String elementKey, int timeoutSeconds, int pollingIntervalMillis) {
		By by = findElementByXpath(elementKey, true);
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(pollingIntervalMillis))
				.ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);

		try {
			Log.info("Waiting for element: " + elementKey + " with timeout: " + timeoutSeconds + "s");
			return fluentWait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (TimeoutException e) {
			Log.error("Element not found within timeout: " + elementKey);
			return null;
		}
	}

	/**********************************************************************
	 * Wait for element to be clickable with dynamic timeout
	 * 
	 * @param elementKey
	 * @param timeoutSeconds
	 * @return
	 *********************************************************************/
	public WebElement waitForElementClickableDynamic(String elementKey, int timeoutSeconds) {
		By by = findElementByXpath(elementKey, true);
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);

		try {
			Log.info("Waiting for element to be clickable: " + elementKey + " with timeout: " + timeoutSeconds + "s");
			return fluentWait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (TimeoutException e) {
			Log.error("Element not clickable within timeout: " + elementKey);
			return null;
		}
	}

	/**********************************************************************
	 * Wait for element to disappear with dynamic timeout
	 * 
	 * @param elementKey
	 * @param timeoutSeconds
	 * @return
	 *********************************************************************/
	public boolean waitForElementToDisappear(String elementKey, int timeoutSeconds) {
		By by = findElementByXpath(elementKey, true);
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring(NoSuchElementException.class);

		try {
			Log.info("Waiting for element to disappear: " + elementKey + " with timeout: " + timeoutSeconds + "s");
			return fluentWait.until(ExpectedConditions.invisibilityOfElementLocated(by));
		} catch (TimeoutException e) {
			Log.error("Element did not disappear within timeout: " + elementKey);
			return false;
		}
	}

	/**********************************************************************
	 * Wait for text to be present in element with dynamic timeout
	 * 
	 * @param elementKey
	 * @param expectedText
	 * @param timeoutSeconds
	 * @return
	 *********************************************************************/
	public boolean waitForTextInElement(String elementKey, String expectedText, int timeoutSeconds) {
		By by = findElementByXpath(elementKey, true);
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);

		try {
			Log.info("Waiting for text '" + expectedText + "' in element: " + elementKey + " with timeout: " + timeoutSeconds + "s");
			return fluentWait.until(ExpectedConditions.textToBePresentInElementLocated(by, expectedText));
		} catch (TimeoutException e) {
			Log.error("Text not found within timeout in element: " + elementKey);
			return false;
		}
	}

	/**********************************************************************
	 * Wait for page to load completely with dynamic timeout
	 * 
	 * @param timeoutSeconds
	 * @return
	 *********************************************************************/
	public boolean waitForPageLoad(int timeoutSeconds) {
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500));

		try {
			Log.info("Waiting for page to load completely with timeout: " + timeoutSeconds + "s");
			return fluentWait.until(new Function<WebDriver, Boolean>() {
				public Boolean apply(WebDriver driver) {
					JavascriptExecutor js = (JavascriptExecutor) driver;
					return js.executeScript("return document.readyState").equals("complete");
				}
			});
		} catch (TimeoutException e) {
			Log.error("Page did not load completely within timeout: " + timeoutSeconds + "s");
			return false;
		}
	}

	/**********************************************************************
	 * Wait for element to have specific attribute value
	 * 
	 * @param elementKey
	 * @param attributeName
	 * @param expectedValue
	 * @param timeoutSeconds
	 * @return
	 *********************************************************************/
	public boolean waitForElementAttribute(String elementKey, String attributeName, String expectedValue, int timeoutSeconds) {
		By by = findElementByXpath(elementKey, true);
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);

		try {
			Log.info("Waiting for attribute '" + attributeName + "' to be '" + expectedValue + "' in element: " + elementKey);
			return fluentWait.until(ExpectedConditions.attributeToBe(by, attributeName, expectedValue));
		} catch (TimeoutException e) {
			Log.error("Attribute not found within timeout in element: " + elementKey);
			return false;
		}
	}

	/**********************************************************************
	 * Wait for element to be selected (for checkboxes, radio buttons)
	 * 
	 * @param elementKey
	 * @param timeoutSeconds
	 * @return
	 *********************************************************************/
	public boolean waitForElementToBeSelected(String elementKey, int timeoutSeconds) {
		By by = findElementByXpath(elementKey, true);
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);

		try {
			Log.info("Waiting for element to be selected: " + elementKey + " with timeout: " + timeoutSeconds + "s");
			return fluentWait.until(ExpectedConditions.elementToBeSelected(by));
		} catch (TimeoutException e) {
			Log.error("Element not selected within timeout: " + elementKey);
			return false;
		}
	}

	/**********************************************************************
	 * Wait for number of elements to be present
	 * 
	 * @param elementKey
	 * @param expectedCount
	 * @param timeoutSeconds
	 * @return
	 *********************************************************************/
	public boolean waitForElementCount(String elementKey, int expectedCount, int timeoutSeconds) {
		By by = findElementByXpath(elementKey, true);
		FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring(NoSuchElementException.class);

		try {
			Log.info("Waiting for " + expectedCount + " elements: " + elementKey + " with timeout: " + timeoutSeconds + "s");
			return fluentWait.until(ExpectedConditions.numberOfElementsToBe(by, expectedCount)) != null;
		} catch (TimeoutException e) {
			Log.error("Expected number of elements not found within timeout: " + elementKey);
			return false;
		}
	}

	/**********************************************************************
	 * Select specified element from dropdown list
	 * 
	 * @param elementKey
	 * @param toSelect
	 *********************************************************************/
	public void selectElementFromDropdownList(String  elementKey, String toSelect) {

		By by = findElementByXpath(elementKey,true);
		try {
			List<WebElement> listElements = driver.findElements(by);
			for (WebElement li : listElements) {
				if (li.getText().equals(toSelect)) {
					li.click();
					break;
				}
			}
		} catch (Exception e) {
			Log.error("Error in finding the element:"+elementKey);
			e.printStackTrace();
		}
		

	}
	
	/**********************************************************************
	 * Select element from the select option list
	 * 
	 * @param elementKey
	 * @param option
	 *********************************************************************/
	public void selectOptionsFromDropdownSelect(String elementKey, String option) {
		
		Select options = new Select(driver.findElement(findElementByXpath(elementKey,true)));
		
		options.selectByVisibleText(option);
	}
	
	public void selectWebElementFromList(String elementKey) {
		driver.findElements(findElementByXpath("//app-questionnaire-list/div/", true));
	}

	public void clickElementByJS(String elementKey) {
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].click();", elementKey);
		} catch (Exception e) {
			System.out.println("Unable to click the element via JavaScript: " + e.getMessage());
		}
	}
	
	public void scrollPageElementToView(String elementKey) {
		WebElement element = driver.findElement(findElementByXpath(elementKey,true));
	      ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	public void loadPage(WebDriver driver) {
		
	      JavascriptExecutor j = (JavascriptExecutor) driver;
	      j.executeScript("return document.readyState").toString().equals("complete");
	}
	
	public boolean checkElementAvailable(String elementKey) {
		By by = findElementByXpath(elementKey,true);
		List<WebElement> elements = driver.findElements(by);

        if (elements != null && !elements.isEmpty()) {
            return true;
        } 
        
        return false;
	}
	
	public void sendKeyEvent(String elementKey, Keys keyEvent) {

		WebElement element = waitElementClickability(elementKey,true);
		element.sendKeys(keyEvent);
	}

	public void keyEnter() throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.delay(300);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.delay(300);
	}
	/**********************************************************************
	 * Returns web element by reading xpath from object repository
	 * 
	 * @param elementKey
	 * @return
	 *********************************************************************/
	public List<WebElement> GetElementListByXpath(String elementKey) {
		try {
			
			return driver.findElements(By.xpath(elementKey));
		} catch (Throwable e) {
			Log.error("Web Element not found for the key - " + elementKey);
			return null;
		}
	}
}
