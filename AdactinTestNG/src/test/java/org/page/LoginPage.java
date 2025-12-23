package org.page;

import org.global.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	private WebElement user;

	public WebElement getUserName() {
		return user;
	}

	@FindBy(id = "password")
	private WebElement password;

	public WebElement getPassword() {
		return password;
	}

	@FindBy(id = "login")
	private WebElement login;

	public WebElement getLogin() {
		return login;
	}

	
	// SearchHotel
		@FindBy(xpath = "//td[text()='Search Hotel ']")
		private WebElement searchHotelText;

		public WebElement getSearchHotelText() {
			return searchHotelText;
		}

		@FindBy(id = "location")
		private WebElement location;

		public WebElement getLocation() {
			return location;
		}

		@FindBy(id = "room_type")
		private WebElement roomtype;

		public WebElement getRoomtype() {
			return roomtype;
		}

		@FindBy(id = "Submit")
		private WebElement search;

		public WebElement getSearch() {
			return search;
		}
		
		// SelectHotelPage
		@FindBy(xpath = "//td[text()='Select Hotel ']")
		private WebElement selectHotelText;

		public WebElement getSelectHotelText() {
			return selectHotelText;
		}

		@FindBy(id = "radiobutton_2")
		private WebElement radioButton1;

		public WebElement getRadioButton1() {
			return radioButton1;
		}

		@FindBy(id = "continue")
		private WebElement buttonContinue;

		public WebElement getButtonContinue() {
			return buttonContinue;
		}

	// BookHotelPage
	// public BookHotelPage() {
	// PageFactory.initElements(driver, this);
	// }

	@FindBy(xpath = "//td[text()='Book A Hotel ']")
	private WebElement bookingHotelText;

	public WebElement getBookingHotelText() {
		return bookingHotelText;
	}

	@FindBy(xpath = "//input[@class='reg_input']")
	private WebElement name;

	public WebElement getName() {
		return name;
	}

	@FindBy(id = "last_name")
	private WebElement lastName;

	public WebElement getLastName() {
		return lastName;
	}

	@FindBy(name = "address")
	private WebElement address;

	public WebElement getAddress() {
		return address;
	}

	@FindBy(id = "cc_num")
	private WebElement cardNumber;

	public WebElement getCardNumber() {
		return cardNumber;
	}

	@FindBy(id = "cc_type")
	private WebElement cardType;

	public WebElement getCardType() {
		return cardType;
	}

	@FindBy(id = "cc_exp_month")
	private WebElement validMonth;

	public WebElement getValidMonth() {
		return validMonth;
	}

	@FindBy(id = "cc_exp_year")
	private WebElement validYear;

	public WebElement getValidYear() {
		return validYear;
	}

	@FindBy(name = "cc_cvv")
	private WebElement cvV;

	public WebElement getCvV() {
		return cvV;
	}

	@FindBy(id = "book_now")
	private WebElement bookNow;

	public WebElement getBookNow() {
		return bookNow;
	}

	// BookingConfirmpage
	@FindBy(xpath = "//td[text()='Booking Confirmation ']")
	private WebElement bookingConfirmText;

	public WebElement getBookingConfirmText() {
		return bookingConfirmText;
	}

	@FindBy(id = "my_itinerary")
	private WebElement itenary;

	public WebElement getItenary() {
		return itenary;
	}

	// Itenary Page
	@FindBy(xpath = "//td[text()='Booked Itinerary']")
	private WebElement itenaryPageText;

	public WebElement getItenaryPageText() {
		return itenaryPageText;
	}

	@FindBy(name = "check_all")
	private WebElement markAll;

	public WebElement getMarkAll() {
		return markAll;
	}

	@FindBy(name = "cancelall")
	private WebElement cancelAll;

	public WebElement getCancelAll() {
		return cancelAll;
	}

	@FindBy(id = "logout")
	private WebElement logOut;

	public WebElement getLogOut() {
		return logOut;
	}

	@FindBy(xpath = "//td[text()='You have successfully logged out. ']")
	private WebElement logoutText;

	public WebElement getLogoutText() {
		return logoutText;
	}

}
