package stepdefinition;

import static org.testng.Assert.assertTrue;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.product_details;
import utilities.ExtentReport;
import utilities.Screenshot;

public class tc7_Not_available_details extends ExtentReport {
	Screenshot screen = new Screenshot();
	product_details pd = new product_details(Hooks.driver);
	public tc7_Not_available_details() {
	    if (extent == null) {
	        extent = new ExtentReports(
	            "C:\\Users\\Administrator\\Desktop\\Selenium demo\\Capstone_Project_Laptops\\laptop_img\\reports.html",
	            true
	        );
	    }
	    logger = extent.startTest("Test 7");
	}
	
	@When("he check product details are not available")
	public void he_check_product_details_are_not_available() {
		    pd.laptop();       
		    pd.selectlaptop();
		    pd.emptyLap();
		    screen.takeScreenshot(Hooks.driver);
		assertTrue(pd.isNoProductDetailsDisplayed(), "Product details are NOT visible!");
	}

	@Then("display it is unavailable")
	public void display_it_is_unavailable() throws InterruptedException {
		try {
    	    Thread.sleep(10000);
    	    screen.takeScreenshot(Hooks.driver);
    	    logger.log(LogStatus.FAIL, "Test7 is Fail");
    	} catch (Exception e) {
    	    Allure.addAttachment("Not available details", e.getMessage());
    	} finally {
    	    Hooks.driver.quit();
    	}
	}

}
