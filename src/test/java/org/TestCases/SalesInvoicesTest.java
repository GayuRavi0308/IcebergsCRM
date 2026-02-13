package org.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.utilities.WaitUtil;
import org.BaseClass.BaseTest;
import org.Pages.SalesInvoicesPage;
import org.jspecify.annotations.Nullable;

	public class SalesInvoicesTest extends BaseTest {

//		// 1️ Verify Sales Invoice Page Loads Successfully
//		@Test(priority = 0)
//		public void verifySalesInvoicePageLoads() {
//			SalesInvoicesPage page = new SalesInvoicesPage(driver);
//			WaitUtil wait=new WaitUtil(driver);
//		    page.clicksales();
//		    page.clicksalesinvoice();
//		    boolean pageLoaded = page.isPageLoaded();
//		    System.out.println("Sales Invoice Page Loaded successfully: " + pageLoaded);
//		    
//		}
//
//	    
//		// 2️ Verify Invoice Counts on Sales Invoice Page
//		@Test(priority = 1)
//		public void verifyInvoiceCounts() throws InterruptedException {
//			SalesInvoicesPage page = new SalesInvoicesPage(driver);
//			WaitUtil wait=new WaitUtil(driver);
//		    page.clicksales();
//		    page.clicksalesinvoice();
//	        Thread.sleep(5000);	        
//		    page.getTotalInvoices();
//		    page.getPaidInvoices();
//		    page.getOverdueInvoices();
//
//		}
//
//      //3 verify search invoice count
//		@Test
//		public void verifyInvoiceCountAfterSearch() throws InterruptedException {
//			SalesInvoicesPage page = new SalesInvoicesPage(driver);
//			WaitUtil wait=new WaitUtil(driver);
//		    page.clicksales();
//	        page.clicksalesinvoice();
//		    wait.Wait();
//		    page.searchInvoice("456");
//		    wait.Wait();
//		    int count = page.getFilteredInvoiceCount();
//		    Assert.assertTrue(count > 0, "No invoices found after search");
//		}
//
//	    //  3 Invalid Search Test
//	    @Test(priority = 3)
//	    public void verifySearchInvalid() {
//	    	SalesInvoicesPage page = new SalesInvoicesPage(driver);
//			WaitUtil wait=new WaitUtil(driver);
//	        page.clicksales();
//	        page.clicksalesinvoice();
//	        page.searchInvoice("INVALID123");
//	        wait.Wait();
//	        boolean noDataDisplayed = page.isNoDataDisplayed();
//	        System.out.println(noDataDisplayed);
//	    }
//
//	    //  4 Export Test
//	    @Test(priority = 4)
//	    public void verifyExportClick() throws InterruptedException {
//	    	SalesInvoicesPage page = new SalesInvoicesPage(driver);
//			WaitUtil wait=new WaitUtil(driver);
//	        page.clicksales();
//	        page.clicksalesinvoice();
//	        Thread.sleep(5000);	        
//	        page.clickExport();
//	        Thread.sleep(5000);	        
//	        String toastMsg = page.getToastMessage(driver);
//	        System.out.println("Toast Message : " + toastMsg);
//	        Assert.assertTrue(toastMsg.contains("Success")); 
//	    }
//
//	    //  5 Create Invoice Navigation
//	    @Test(priority = 5)
//	    public void verifyCreateInvoiceClick() {
//	    	SalesInvoicesPage page = new SalesInvoicesPage(driver);
//			WaitUtil wait=new WaitUtil(driver);
//	        page.clicksales();
//	        page.clicksalesinvoice();
//	        page.clickCreateInvoice();
//	        String currentUrl = driver.getCurrentUrl();
//	        System.out.println(currentUrl);
//	    }
//		
//	    // 6 Back to invoice button
//	    @Test(priority = 6)
//	    public void verifybackinvoicebtn() {
//	    	SalesInvoicesPage page = new SalesInvoicesPage(driver);
//			WaitUtil wait=new WaitUtil(driver);
//	        page.clicksales();
//	        page.clicksalesinvoice();
//	        page.clickCreateInvoice();
//	        page.backinvoicebtn();
//	        String currentUrl = driver.getCurrentUrl();
//	        System.out.println(currentUrl);
//	    }
		
		 // 7 Back to invoice button
		@Test(priority = 6)
		public void verifyAddPartyWithoutProjectShowsValidation() {

		    SalesInvoicesPage page = new SalesInvoicesPage(driver);
		    page.clicksales();
		    page.clicksalesinvoice();
		    page.clickCreateInvoice();
		    page.clickaddparty();
		    String toastMsg = page.getProjectValidationMessage();
		    System.out.println("Validation Message: " + toastMsg);
		    Assert.assertEquals(
		            toastMsg,
		            "Please select a project first"
		    );
		}
		
		
		
	    
	}


