package org.Pages;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;
import org.utilities.WaitUtil;

public class SalesInvoicesPage {

    WebDriver driver;

    public SalesInvoicesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    WaitUtil wait=new WaitUtil(driver);

    // ========= LOCATORS =========
    
    @FindBy(xpath = "//button[@data-bs-title=\"Sales\"]")
    WebElement salesmenu;
    
    @FindBy(xpath = "//button[text()=\"Sales Invoices\"]")
    WebElement salesinvoicemenu;

    @FindBy(xpath = "//h1[contains(text(),'Sales Invoices')]")
    WebElement pageTitle;

    @FindBy(xpath="//*[text()='Total Invoices']/following::div[1]")
    WebElement totalInvoices;

    @FindBy(xpath="//*[text()='Paid Invoices']/following::div[1]")
    WebElement paidInvoices;

    @FindBy(xpath="//*[text()='Overdue Invoices']/following::div[1]")
    WebElement overdueInvoices;
    
    @FindBy(xpath = "//input[@type='text']")
    WebElement searchBox;   

    @FindBy(xpath = "//button[text()=' Export Excel']")
    WebElement exportBtn;
    
    @FindBy(xpath = "(//div[contains(@class,'Toast')])[1]")
    WebElement successToast;

    @FindBy(xpath = "//button[text()='+ Create Sales Invoice']")
    WebElement createInvoiceBtn;

    @FindBy(xpath = "//table//tbody/tr")
    List<WebElement> invoiceRows;

    @FindBy(xpath = "//select[contains(@class,'page')]")
    WebElement pageSizeDropdown;

    @FindBy(xpath = "//select[contains(@class,'status')]")
    WebElement statusFilter;

    @FindBy(xpath = "//table/tbody/tr[1]//button")
    WebElement firstActionMenu;

    @FindBy(xpath = "(//h3[text()='No invoices found'])[1]")
    WebElement noDataMsg;
    
    // ========= CREATE PAGE LOCATORS =========
    
    @FindBy(xpath = "(//button[@class='sc-bZEtzu fksFci'])[1]")
    WebElement backinvoice;
    
    @FindBy(xpath = "//option[text()='Select Project *']")
    WebElement selectprojectdrpdwn;
    
    @FindBy(xpath = "//option[@value='8']")
    WebElement chooseproject;
    
    @FindBy(xpath = "//option[text()='Select Project *']")
    WebElement selectproject;
    
    @FindBy(xpath="//div[@class='sc-fJXYOE cZxoNF']")
    WebElement addPartyBtn;

    @FindBy(xpath="//div[contains(text(),'Please select a project')]")
    WebElement projectValidationMsg;

    @FindBy(id="partyDropdown")
    WebElement partyDropdown;

    @FindBy(xpath="//label[contains(text(),'CGST')]")
    WebElement cgstLabel;

    @FindBy(xpath="//label[contains(text(),'SGST')]")
    WebElement sgstLabel;

    @FindBy(xpath="//label[contains(text(),'IGST')]")
    WebElement igstLabel;
    	


    // ========= ACTION METHODS =========
    
    public void clicksales() {
        salesmenu.click();
    }
    
    public void clicksalesinvoice() {
        salesinvoicemenu.click();
    }

    public boolean isPageLoaded() {
        return pageTitle.isDisplayed();
    }
    
    public int getTotalInvoices() {
        int total = Integer.parseInt(totalInvoices.getText());
        System.out.println("Total Invoices Count : " + total);
        return total;
    }

    public int getPaidInvoices() {
        int paid = Integer.parseInt(paidInvoices.getText());
        System.out.println("Paid Invoices Count : " + paid);
        return paid;
    }

    public int getOverdueInvoices() {
        int overdue = Integer.parseInt(overdueInvoices.getText());
        System.out.println("Overdue Invoices Count : " + overdue);
        return overdue;
    }

    public void searchInvoice(String text) {
        searchBox.clear();
        searchBox.sendKeys(text);
    }
    
    public int getFilteredInvoiceCount() {

        int count = invoiceRows.size();
        System.out.println("Filtered Invoice Count : " + count);
        return count;
    }
    
    public String getProjectValidationMessage() {
        wait.waitForVisibility(projectValidationMsg);
        return projectValidationMsg.getText();
    }
   
    public void clickExport() {
        exportBtn.click();
    }
    
    public void clickaddparty() {
    	addPartyBtn.click();
    }

    public void clickCreateInvoice() {
        createInvoiceBtn.click();
    }

    public void openFirstActionMenu() {
        firstActionMenu.click();
    }

    public boolean isNoDataDisplayed() {
        try {
            return noDataMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    
    // ========= CREATE PAGE ACTION METHODS =========
    
    public void backinvoicebtn() {
    	backinvoice.click();
    }
    
    public void Clickproject() {
    	selectproject.click();
    }
    
}
