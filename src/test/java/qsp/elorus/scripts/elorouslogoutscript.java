package qsp.elorus.scripts;

import org.testng.annotations.Test;

import qsp.elorus.generic.basetest;
import qsp.elorus.pages.InitialisePages;

public class elorouslogoutscript extends basetest {
	@Test
	public void elorouslogoutscript()  {
		/* creates an object of initialize pages */
		InitialisePages pages = new InitialisePages(driver);
		/* enters username */
		pages.elorusLogin.setUsername("thanushreeqspider@gmail.com");
		/* enters password */
		pages.elorusLogin.setPassword("Thanu@8147");
		/* Click on signIn */
		pages.elorusLogin.clickSignIn();
		/* Click on Profile / Dropdown */
		pages.elorusHome.clickUserMenu();
		/* Click on Logout */
		pages.elorusHome.clickLogout();
	}
}