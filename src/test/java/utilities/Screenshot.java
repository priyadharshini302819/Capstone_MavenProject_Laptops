package utilities;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
    private static int i=111;
	
	public void takeScreenshot(WebDriver driver) {
	    try {
	    	File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(screenshot, new File("C:\\Users\\Administrator\\Desktop\\Selenium demo\\Capstone_Project_Laptops\\laptop_img\\Erroro"+i+".jpeg"));
            i++;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}




    