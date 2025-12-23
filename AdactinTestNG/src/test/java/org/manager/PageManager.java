package org.manager;

import org.global.BaseClass;
import org.page.LoginPage;
//import org.page.SearchHotelPage;
/*import org.page.BookHotelPage;
import org.page.BookingConfirmPage;
import org.page.ItenaryPage;
import org.page.LoginPage;
import org.page.SearchHotelPage;
import org.page.SelectHotelPage;*/

public class PageManager extends BaseClass{

	private LoginPage loginPage;
	/*private SearchHotelPage searchHotelPage;
	private SelectHotelPage selectHotelPage;
	private BookHotelPage bookHotelPage;
	private BookingConfirmPage bookingConfirmPage;
	private ItenaryPage itenaryPage;*/

	public LoginPage getLoginPage() {

		return (loginPage == null) ? loginPage = new LoginPage() : loginPage;
	}

	/*public SearchHotelPage getSearchHotelPage() {
		return (searchHotelPage == null) ? searchHotelPage = new SearchHotelPage() : searchHotelPage;

	}

	public SelectHotelPage getSelectHotelPage() {
		return (selectHotelPage == null) ? selectHotelPage = new SelectHotelPage() : selectHotelPage;
	}

	public BookHotelPage getBookHotelPage() {
		return (bookHotelPage == null) ? bookHotelPage = new BookHotelPage() : bookHotelPage;
	}

	public BookingConfirmPage getBookingConfirmPage() {
		return (bookingConfirmPage == null) ? bookingConfirmPage = new BookingConfirmPage() : bookingConfirmPage;
	}

	public ItenaryPage getItenaryPage() {
		return (itenaryPage == null) ? itenaryPage = new ItenaryPage() : itenaryPage;
	}*/

}
