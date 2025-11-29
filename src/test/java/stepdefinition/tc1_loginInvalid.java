package stepdefinition;

import java.time.Duration;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.login;
import utilities.ExtentReport;
import utilities.Screenshot;


public class tc1_loginInvalid extends ExtentReport {
	
	login login= new login(Hooks.driver);
	Screenshot screen = new Screenshot();
	
	
    @When("he enters invalid details {string} and {string}")
    public void he_enters_invalid_details(String string, String string2) throws InterruptedException {
    	Hooks.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 logger = extent.startTest("Test 2");
    	
        login.menu();
        Thread.sleep(2000);
        login.enterUserName(string);
        login.enterPassword(string2);
        Thread.sleep(10000);
        login.enterButton();
    }

    @Then("he gets error")
    public void he_gets_error() throws InterruptedException {
    	try {
    	    Thread.sleep(2000);
    	    screen.takeScreenshot(Hooks.driver);
    	    logger.log(LogStatus.FAIL, "Test1 is Fail");
    	} catch (Exception e) {
    	    Allure.addAttachment("Valid Login Failed", e.getMessage());
    	} finally {
    	    Hooks.driver.quit();
    	}
  
    }


}
