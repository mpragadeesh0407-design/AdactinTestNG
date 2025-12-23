package org.global;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	public static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static Select select;
	public static Actions actions;
	public static File file;
	public static Workbook workbook;
	public static Sheet sheet;
	public static Row row;
	public static Cell cell;

	public void getDriver(String Browser) {
		switch (Browser) {
		case "Chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;
		case "Edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Invalid Browser Type");
			break;
		}

	}

	public void winMax() {
		driver.manage().window().maximize();

	}

	public void launchUrl(String browserUrl) {
		driver.get(browserUrl);

	}

	public void sendKeysByJava(WebElement element, String keystoSend) {
		element.sendKeys(keystoSend);

	}

	public void mouseClick(WebElement element) {
		element.click();

	}

	public void sendKeysByJS(WebElement element, String keysToSend) {
		js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", element);

	}

	public void clickByJS(WebElement element) {
		js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", element);

	}

	public void takeScreenShot(String name) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotAs,
				new File("C:\\Users\\praga\\OneDrive\\Pictures\\Screenshots\\New folder\\" + name + ".jpeg"));
	}

	public void scrollByJs(String scrollType, WebElement element) {

		switch (scrollType) {
		case "Up":
			js.executeScript("arguments[0].scrollIntoView(false)", element);
			break;
		case "Down":
			js.executeScript("arguments[0].scrollIntoView(true)", element);
			break;
		default:
			System.out.println("Invalid scroll type");
			break;
		}

	}

	public void keyMethods(String keyType, WebElement element) throws AWTException {
		Robot r = new Robot();
		switch (keyType) {
		case "Up":
			r.keyPress(KeyEvent.VK_UP);
			r.keyRelease(KeyEvent.VK_UP);
			break;
		case "Down":
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
			break;
		case "Enter":
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
			break;
		default:
			System.out.println("Invalid keyType");
			break;
		}

	}

	public void selectByValue(WebElement element, String value) {
		select = new Select(element);
		select.selectByValue(value);
	}

	public void selectByText(WebElement element, String text) {
		select = new Select(element);
		select.selectByVisibleText(text);
	}

	public void windowsHandling(int childWindowIndex) {

		String parentWindowsID = driver.getWindowHandle();
		Set<String> allWindowsID = driver.getWindowHandles();

		// To Create Empty List
		List<String> list = new LinkedList<String>();
		// ADd all the Set value(WindowsID) into List
		list.addAll(allWindowsID);

		// To get Required ChildWindosID based on Index
		String childWindowsID = list.get(childWindowIndex);
		// To switch to required windows
		driver.switchTo().window(childWindowsID);

	}

	public String getWindowsID(int childWindowIndex) {

		String parentWindowsID = driver.getWindowHandle();
		Set<String> allWindowsID = driver.getWindowHandles();

		// To Create Empty List
		List<String> list = new LinkedList<String>();
		// ADd all the Set value(WindowsID) into List
		list.addAll(allWindowsID);

		// To get Required ChildWindosID based on Index
		String childWindowsID = list.get(childWindowIndex);

		return childWindowsID;

	}

	public void switchToWindows(String childWindowsID) {
		driver.switchTo().window(childWindowsID);

	}

	public String readExcel(int rownum, int cellnum) throws IOException {
		File file = new File("C:\\Users\\praga\\eclipse-workspace\\AdactinTestNG\\DataBase\\adactin.xlsx");
		FileInputStream fileInputStream = new FileInputStream(file);
		workbook = new XSSFWorkbook(fileInputStream);
		sheet = workbook.getSheet("Sheet1");
		row = sheet.getRow(rownum);
		cell = row.getCell(cellnum);
		CellType cellType = cell.getCellType();
		String value = null;
		switch (cellType) {
		case STRING:
			value = cell.getStringCellValue();
			break;
		case NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				Date dateCellValue = cell.getDateCellValue();
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
				value = simpleDateFormat.format(dateCellValue);

			} else {
				double numericCellValue = cell.getNumericCellValue();
				BigDecimal valueOf = BigDecimal.valueOf(numericCellValue);
				value = valueOf.toString();
			}
			break;
		default:
			break;
		}

		return value;
	}

	public void writeExcel(WebElement element, int rownum, int cellnum) throws IOException {

		cell = sheet.getRow(rownum).getCell(cellnum);

		if (element.isDisplayed()) {
			cell.setCellValue("PASS");
		} else {
			cell.setCellValue("FAIL");
		}

		FileOutputStream fileOutputStream = new FileOutputStream(file);

		workbook.write(fileOutputStream);
	}

	public void userWriteExcel(WebElement element, int rownum, int column, String value) throws IOException {

		cell = sheet.getRow(rownum).createCell(column);

		if (element.isDisplayed()) {
			cell.setCellValue(value);
		}

		FileOutputStream fileOutputStream = new FileOutputStream(file);
		workbook.write(fileOutputStream);

	}

	public void actionDragAndDrop(WebElement source, WebElement target) {
		actions = new Actions(driver);
		actions.dragAndDrop(source, target).build().perform();

	}

	public void navigation(String commands) {

		switch (commands) {
		case "refresh":
			driver.navigate().refresh();
			break;

		case "forward":
			driver.navigate().forward();
			break;

		case "back":
			driver.navigate().back();
			;
			break;

		default:
			System.out.println("InValid_Commands");
			break;
		}

	}

	public void sleep(long millis) throws InterruptedException {
		Thread.sleep(millis);
	}

	public void handleAlert() {
		Alert alert = driver.switchTo().alert();
		alert.accept();

	}

}

