package qsp.elorus.generic;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

/* classes with library function or utility methods */
/* Method to read the data from excel */
public class webActionUtil {

	WebDriver driver;

	public webActionUtil(WebDriver driver) {
		this.driver = driver;

	}
	/* Method to validate wrt title */

	public static String getData(String path, String sn, int r, int c) {
		try {
			FileInputStream fin = new FileInputStream(path);
			Workbook book = WorkbookFactory.create(fin);
			String data = book.getSheet(sn).getRow(r).getCell(c).getStringCellValue();
			return data;
		} catch (Exception e) {
			return null;
		}
	}

	/* Method to validate wrt title */
	public void validateTitle(String expectedTitle) {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.titleIs(expectedTitle));
			System.out.println("Pass:Title is matching");
		} catch (Exception e) {
			System.out.println("Failed: Title is not matching");
			Assert.fail();
		}
	}

	/* Method to validate wrt url */
	public void validateUrl(String expectedUrl) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.urlToBe(expectedUrl));
			System.out.println("Pass:url is matching");
		} catch (Exception e) {
			System.out.println("Failed: url is not matching");
			Assert.fail();
		}
	}

	/* Method to validate wrt visibility of element */
	public void validateVisibility(WebElement element) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(element));
			System.out.println("Pass:element is visible");
		} catch (Exception e) {
			System.out.println("Failed: element is not visible");
			Assert.fail();
		}
	}

	/* method to handle file upload pop up */
	public void fileUpload(String path) throws Throwable {

		/* writes the location into the clipboard */
		StringSelection obj = new StringSelection(path);

		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(obj, null);
		/* creates an object of robot class */
		Robot r = new Robot();
		/* presses crtl+v */
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		/* releases crtl+v */
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		/* presses enter */
		r.keyPress(KeyEvent.VK_ENTER);
		/* releases enter */
		r.keyRelease(KeyEvent.VK_ENTER);
	}

	/* method to handle multiple windows */
	public void multiplewindows() {

		/* retrives the handle of main window */
		String mainwindow = driver.getWindowHandle();
		System.out.println(mainwindow);
		/* retrives the handle of main window */
		Set<String> allwindows = driver.getWindowHandles();

		for (String lv : allwindows) {
			driver.switchTo().window(lv);
			if (!lv.contentEquals(mainwindow)) {
				driver.close();
			}
		}
		driver.switchTo().window(mainwindow);
	}

	/* method to handle multipletabs */
	public void multipleTabs() {
		/* retrives the handle of old tab */
		String oldTab = driver.getWindowHandle();
		/* retrives the handle of main window */
		Set<String> allTabs = driver.getWindowHandles();

		for (String lv : allTabs) {
			driver.switchTo().window(lv);
			if (lv.contentEquals(oldTab)) {
				driver.close();
			}
		}
	}

	/* method to capture Screenshot */
	public void CaptureScreenShot(String FSName) {
		TakesScreenshot tdriver = (TakesScreenshot) driver;
		/* Captures the screenshot and return it in the form of File class object */
		File src = tdriver.getScreenshotAs(OutputType.FILE);
		/* Creates File class object connected to p1.png */
		File dest = new File(basetest.UserDir + "\\screenshot\\" + FSName + ".png");
		/* Copies the content from src to dest */
		try {
			FileUtils.copyFile(src, dest);
		} catch (IOException e) {

		}
	}
}