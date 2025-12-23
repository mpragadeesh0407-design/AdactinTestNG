package org.base;

import java.io.IOException;

import org.global.BaseClass;
import org.manager.PageManager;
import org.openqa.selenium.By;
import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class TC01_AdactinLogin extends BaseClass {
	public static BaseClass base = new BaseClass();
	public static PageManager pageManager = new PageManager();

	@Test(priority=1)
	public static void BrowserLaunch() {
		try {
			base.getDriver(base.readExcel(4, 1));
			base.launchUrl(base.readExcel(1, 1));
			base.winMax();
			WebElement user = pageManager.getLoginPage().getUserName();
			base.sendKeysByJava(user, base.readExcel(2, 1));
			WebElement password = pageManager.getLoginPage().getPassword();
			base.sendKeysByJava(password, base.readExcel(3, 1));
			WebElement login = pageManager.getLoginPage().getLogin();
			base.mouseClick(login);
			WebElement searchHotelText = pageManager.getLoginPage().getSearchHotelText();
			if (searchHotelText.isDisplayed()) {
				System.out.println("User loged In\t" + searchHotelText.getText() + "\tpage");
			} else {
				System.out.println("User logged Out\t" + searchHotelText.getText() + "\tpage");
			}

		} catch (SessionNotCreatedException e) {
			System.out.println("Check Browser Version _ " + e.getMessage());
		} catch (WebDriverException e) {
			System.out.println("Check WebDriver Version _ " + e.getMessage());
		} catch (IOException e) {
			System.out.println("Check Data access Version _ " + e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	@Test(priority=2)
	public void SearchingHotelPage() {
		try {
			WebElement location = pageManager.getLoginPage().getLocation();
			base.selectByValue(location, "Melbourne");
			WebElement roomtype = pageManager.getLoginPage().getRoomtype();
			base.selectByValue(roomtype, "Deluxe");
			WebElement search = pageManager.getLoginPage().getSearch();
			base.mouseClick(search);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		WebElement selectHotelText = pageManager.getLoginPage().getSelectHotelText();
		boolean displayed2 = selectHotelText.isDisplayed();
		if (displayed2) {
			System.out.println("User loged In\t" + selectHotelText.getText() + "\tpage");
		} else {
			System.out.println("User logged Out\t" + selectHotelText.getText() + "\tpage");
		}
	}
	@Test(priority=3)
	public void SelectHotelPage() {
		try {
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		WebElement selectHotelText = pageManager.getLoginPage().getSelectHotelText();
		boolean displayed2 = selectHotelText.isDisplayed();
		if (displayed2) {
			System.out.println("User loged In\t" + selectHotelText.getText() + "\tpage");
		} else {
			System.out.println("User logged Out\t" + selectHotelText.getText() + "\tpage");
		}

	}

	@Test(priority=4)
	public void BookingHotelPage() {
		try {
			WebElement radioButton1 = pageManager.getLoginPage().getRadioButton1();
			base.mouseClick(radioButton1);
			WebElement buttonContinue = pageManager.getLoginPage().getButtonContinue();
			base.clickByJS(buttonContinue);
			WebElement bookingHotelText = pageManager.getLoginPage().getBookingHotelText();
			if (bookingHotelText.isDisplayed()) {

				System.out.println("User is in " + bookingHotelText.getText() + " Page");

			} else {
				System.out.println("User is Not in " + bookingHotelText.getText() + " Page");
			}
			pageManager.getLoginPage().getName().sendKeys("Pragadeesh");
			pageManager.getLoginPage().getLastName().sendKeys("ManiRaj");
			WebElement address = pageManager.getLoginPage().getAddress();
			base.sendKeysByJava(address, "tiruvannamalai");
			pageManager.getLoginPage().getCardNumber().sendKeys("1234567887654321");
			WebElement cardType = pageManager.getLoginPage().getCardType();
			base.selectByValue(cardType, "MAST");
			WebElement validMonth = pageManager.getLoginPage().getValidMonth();
			base.selectByValue(validMonth, "7");
			WebElement validYear = pageManager.getLoginPage().getValidYear();
			base.selectByText(validYear, "2020");
			pageManager.getLoginPage().getCvV().sendKeys("786");
			pageManager.getLoginPage().getBookNow().click();
			base.sleep(9000);
			WebElement bookingConfirmText = pageManager.getLoginPage().getBookingConfirmText();
			if (bookingConfirmText.isDisplayed()) {

				System.out.println("User is in " + bookingConfirmText.getText() + " Page");

			} else {
				System.out.println("User is Not in " + bookingConfirmText.getText() + " Page");
			}
			pageManager.getLoginPage().getItenary().click();

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	@Test(priority=5)
	public static void ItenaryPage() {
		try {
			WebElement itenaryPageText = pageManager.getLoginPage().getItenaryPageText();
			if (itenaryPageText.isDisplayed()) {

				System.out.println("User is in " + itenaryPageText.getText() + " Page");

			} else {
				System.out.println("User is Not in " + itenaryPageText.getText() + " Page");
			}
			pageManager.getLoginPage().getMarkAll().click();
			pageManager.getLoginPage().getCancelAll().click();
			base.sleep(9000);
			base.handleAlert();
			pageManager.getLoginPage().getLogOut().click();
			WebElement logoutText = pageManager.getLoginPage().getLogoutText();
			if (logoutText.isDisplayed()) {

				System.out.println("User " + logoutText.getText() + " Page");

			} else {
				System.out.println("User  " + logoutText.getText() + " Page");
			}
			driver.findElement(By.xpath("//a[text()='Click here to login again']")).click();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

}
