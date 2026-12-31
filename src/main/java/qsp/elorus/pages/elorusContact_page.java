package qsp.elorus.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class elorusContact_page {

    @FindBy(xpath = "//span[text()='Add']/parent::a")
    private WebElement btnAdd;

    @FindBy(xpath = "//span[text()='Bulk import']/parent::a")
    private WebElement btnBulkimport;

    public elorusContact_page(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickAdd() {
        btnAdd.click();
    }

    public void clickBulkImport() {
        btnBulkimport.click();
    }
}