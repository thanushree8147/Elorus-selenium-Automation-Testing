package qsp.elorus.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class elorusAddContact_page {

    @FindBy(name = "first_name")
    private WebElement tbfirst_name;

    @FindBy(name = "last_name")
    private WebElement tblast_name;

    @FindBy(name = "company")
    private WebElement tbcompany;

    @FindBy(name = "profession")
    private WebElement tbprofession;

    @FindBy(xpath = "//span[text()='Save']/parent::a")
    private WebElement btnsave;

    public elorusAddContact_page(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void setFirstName(String fn) {
        tbfirst_name.sendKeys(fn);
    }

    public void setLastName(String ln) {
        tblast_name.sendKeys(ln);
    }

    public void setCompany(String company) {
        tbcompany.sendKeys(company);
    }

    public void setProfession(String profession) {
        tbprofession.sendKeys(profession);
    }

    public void clickSave() {
        btnsave.click();
    }
}