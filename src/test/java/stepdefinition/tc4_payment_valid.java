package stepdefinition;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.*;
import io.qameta.allure.Allure;
import pageObject.payment;
import utilities.ExtentReport;
import utilities.Screenshot;

public class tc4_payment_valid extends ExtentReport {
	payment pay=new payment(Hooks.driver);
	Screenshot screen = new Screenshot();
	
	@When("the user has a product in the cart")
	public void the_user_has_a_product_in_the_cart() throws InterruptedException {
		logger = extent.startTest("Test 3");
		int count = pay.menucart();
        if (count == 0) {
            pay.laptop();
            pay.selectlaptop();
            pay.Addcart();
        }
        pay.Clickmenucart();
        Thread.sleep(10000);

        pay.checkout();
        Thread.sleep(10000);
        
        pay.nextbutton();
        Thread.sleep(10000);
        pay.saypay();
    }
	@When("he selects SafePay and enters {string} and {string}")
	public void he_selects_SafePay_and_enters_and(String username,String password) {
	    pay.username_pay(username);
	    pay.userpass_pay(password);
	}

	@Then("he completes the payment")
	public void he_completes_the_payment() throws InterruptedException {
	   Thread.sleep(2000);
	   logger.log(LogStatus.PASS,"Test4 is Pass");
	   screen.takeScreenshot(Hooks.driver);
	   pay.payment();
	   Allure.step("Valid Payment Passed");
	}
}
