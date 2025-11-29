package stepdefinition;

import java.time.Duration;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.login;
import utilities.ExtentReport;
import utilities.Screenshot;
public class tc2_login_valid extends ExtentReport {

    login login;
    Screenshot screen = new Screenshot();
    

    @When("he enters the valid {string} and {string}")
    public void he_enters_the_valid_and(String username, String password) {
    	Hooks.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 logger = extent.startTest("Test 1");
    	login = new login(Hooks.driver);
        login.menu(); 
        login.enterUserName(username);
        login.enterPassword(password);
        login.enterButton();
    }

    @Then("he goes to home page")
    public void he_goes_to_home_page() throws InterruptedException {
    	Thread.sleep(2000);      
       screen .takeScreenshot(Hooks.driver);
       logger.log(LogStatus.PASS,"Test2 is pass");
       Allure.step("Valid Login Passed");
       Hooks.driver.quit();
    }

}

