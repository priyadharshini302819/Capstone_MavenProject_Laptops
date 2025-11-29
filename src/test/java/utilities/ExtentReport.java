
package utilities;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class ExtentReport{

    public static ExtentReports extent;
    public static ExtentTest logger;
    public static WebDriver driver;
    
    @BeforeSuite
    public void startTest(){
        extent = new ExtentReports("C:\\Users\\Administrator\\Desktop\\Selenium demo\\Capstone_Project_Laptops\\laptop_img\\reports.html", true);
    }
    @AfterSuite
    public void endTest(){
    	extent.flush();
    }
}
