package stepdefinition;

import static org.testng.Assert.assertTrue;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.product_details;
import utilities.ExtentReport;
import utilities.Screenshot;

public class tc6_available_details extends ExtentReport {
	Screenshot screen = new Screenshot();
	product_details pd = new product_details(Hooks.driver);
	
	public tc6_available_details() {
		 logger = extent.startTest("Test 6");
    }
	
	@When("he check product details available")
	public void he_check_product_details_available() {
		pd.laptop();       
	    pd.selectlaptop();
	    screen.takeScreenshot(Hooks.driver);
	    assertTrue(pd.isProductDetailsDisplayed(), "Product details are  visible!");
	}

	@Then("display it is available")
	public void display_it_is_available() throws InterruptedException {
		Thread.sleep(10000);
		logger.log(LogStatus.PASS,"Test6 is Pass");
		screen.takeScreenshot(Hooks.driver);
		Hooks.driver.quit();
		 Allure.step("Available details Passed");
	}

}
