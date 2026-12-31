package qsp.elorus.pages;

import org.openqa.selenium.WebDriver;
/*class to initialise POM pages*/
public class InitialisePages {
	public elorusLogin_Page elorusLogin;
	public ElorusHome_page elorusHome;
	public elorusContact_page elorusContact;
	public elorusAddContact_page elorusAddContact;

	public InitialisePages(WebDriver driver) {
		this.elorusLogin = new elorusLogin_Page(driver);
		this.elorusHome = new ElorusHome_page(driver);
		this.elorusContact = new elorusContact_page(driver);
		this.elorusAddContact = new elorusAddContact_page(driver);

	}

}
