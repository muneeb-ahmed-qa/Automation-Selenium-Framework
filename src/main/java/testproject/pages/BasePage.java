package testproject.pages;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.*;

import testproject.utility.Constants;
import testproject.utility.Log;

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

		// waitClickability(by);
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
		List<WebElement> elementList = driver.findElements(findElementByXpath("//app-questionnaire-list/div/", true));
		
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
		// Javascript executor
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
