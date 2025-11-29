package stepdefinition;

import java.time.Duration;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.payment;
import utilities.ExtentReport;
import utilities.Screenshot;

public class tc5_payment_invalid extends ExtentReport {
	payment pay=new payment(Hooks.driver);
	Screenshot screen = new Screenshot();
	
	@When("the user has a products in the cart")
	public void the_user_has_a_products_in_the_cart() throws InterruptedException {
		Hooks.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		logger = extent.startTest("Test 4");
		
		int count = pay.menucart();
        if (count == 0) {
            pay.laptop();
            pay.selectlaptop();
            pay.Addcart();
        }
        pay.Clickmenucart();

        pay.checkout();
        
        pay.nextbutton();
        Thread.sleep(10000);
        screen.takeScreenshot(Hooks.driver);
        pay.saypay();
        
	   
	}

	@When("he selects SafePay and enter {string} and {string}")
	public void he_selects_safe_pay_and_enter_and(String string, String string2) {
		 pay.username_pay(string);
		 pay.userpass_pay(string2);
	}

	@Then("he should see a payment error")
	public void he_should_see_a_payment_error() throws InterruptedException {
		try {
    	    Thread.sleep(10000);
    	    screen.takeScreenshot(Hooks.driver);
    	    logger.log(LogStatus.FAIL, "Test5 is Fail");
    	} catch (Exception e) {
    	    Allure.addAttachment("Invalid Payment Failed", e.getMessage());
    	} finally {
    	    Hooks.driver.quit();
    	}
		
	}


}
