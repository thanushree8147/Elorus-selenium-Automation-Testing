package qsp.elorus.contactScripts;

import org.testng.annotations.Test;

import qsp.elorus.dataproviders.elorusDataproviders;
import qsp.elorus.generic.basetest;
import qsp.elorus.pages.InitialisePages;

public class elorousaddcontactscript extends basetest{

	@Test(dataProviderClass = elorusDataproviders.class,dataProvider = "elorusAddContactDP")
	public void elorousaddcontactscript(String un, String pwd, String fn, String ln, String com, String pro) {
		/* creates an object of initialize pages */
		InitialisePages pages = new InitialisePages(driver);

		/* --- First Login madbeku --- */
		pages.elorusLogin.setUsername(un);
		pages.elorusLogin.setPassword(pwd);
		pages.elorusLogin.clickSignIn();
		
		pages.elorusHome.clickContacts();

		pages.elorusContact.clickAdd();
		/* --- Iga Add Contact --- */
		/* identifies firstname and enters data */
		pages.elorusAddContact.setFirstName(fn);
		/* identifies lastname and enters data */
		pages.elorusAddContact.setLastName(ln);
		/* identifies company and enters data */
		pages.elorusAddContact.setCompany(com);
		/* identifies profession and enters data */
		pages.elorusAddContact.setProfession(pro);
		/* click save */
		pages.elorusAddContact.clickSave();
	}
}