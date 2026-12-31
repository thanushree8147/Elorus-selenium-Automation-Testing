package qsp.elorus.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElorusHome_page {

    @FindBy(xpath = "//a[@title='Invoices']")
    private WebElement lnkInvoices;

    @FindBy(xpath = "//a[@title='Expenses']")
    private WebElement lnkExpenses;

    @FindBy(xpath = "//a[@title='Projects']")
    private WebElement lnkProjects;

    @FindBy(xpath = "//a[@title='Time']")
    private WebElement lnkTime;

    @FindBy(xpath = "//a[@title='Contacts']")
    private WebElement lnkContacts;

    @FindBy(xpath = "//a[@title='Estimates']")
    private WebElement lnkEstimates;

    @FindBy(xpath = "//a[@title='User menu']")
    private WebElement btnUserMenu;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement btnLogout;

    /* Constructor */
    public ElorusHome_page(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    /* Methods  to click Invoices*/
    public void clickInvoices() {
        lnkInvoices.click();
    }
    /* Methods  to click Expenses*/
    public void clickExpenses() {
        lnkExpenses.click();
    }
    /* Methods  to click projects*/
    public void clickProjects() {
        lnkProjects.click();
    }
    /* Methods  to click time*/
    public void clickTime() {
        lnkTime.click();
    }
    /* Methods  to click Contacts*/
    public void clickContacts() {
        lnkContacts.click();
    }
    
    /* Methods  to click Estimates*/
    public void clickEstimates() {
        lnkEstimates.click();
    }
    
    /* Methods  to click Estimates*/
    public void clickUserMenu() {
        lnkEstimates.click();
    }

    public void clickLogout() {
        btnUserMenu.click();
        btnLogout.click();
    }
}