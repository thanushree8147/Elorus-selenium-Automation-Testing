package qsp.elorus.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class elorusLogin_Page {

    @FindBy(id = "id_email")
    private WebElement tbusername;

    @FindBy(name = "password")
    private WebElement tbpassword;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement btnSignIn;

    /* Method to enter username - IDU MISSING ITHU */
    public void setUsername(String un) {
        tbusername.sendKeys(un);
    }

    /* Method to enter password */
    public void setPassword(String pw) {
        tbpassword.sendKeys(pw);
    }

    /* Method to click on sign-in - ONDE METHOD SAKU */
    public void clickSignIn() {
        btnSignIn.click();
    }

    /* Constructor */
    public elorusLogin_Page(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}