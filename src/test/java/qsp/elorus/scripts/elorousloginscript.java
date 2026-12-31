package qsp.elorus.scripts;

import org.testng.annotations.Test;

import qsp.elorus.generic.basetest;
import qsp.elorus.pages.InitialisePages;

public class elorousloginscript extends basetest {
	@Test
	public void elorousloginscript () {
	/*creates an object of initialize pages*/
	InitialisePages pages = new InitialisePages(driver);
	/* enters username */
	pages.elorusLogin.setUsername(prop.getProperty("username"));
	/* enters password */
	pages.elorusLogin.setPassword(prop.getProperty("password"));
	/* Click on signIn */
	pages.elorusLogin.clickSignIn();
	actionUtil.validateTitle("Contacts");
}
}