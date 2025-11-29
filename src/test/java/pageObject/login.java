package pageObject;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class login

{
	WebDriver driver;
	
	
	public login(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void menu() 
	{
		 driver.findElement(By.id("menuUser")).click();
	}
	
	public void enterUserName(String s)
	{
		driver.findElement(By.name("username")).sendKeys(s);
	}
	public void enterPassword(String p)
	{
		driver.findElement(By.name("password")).sendKeys(p);
	}
	public void enterButton()
	{
		driver.findElement(By.id("sign_in_btn")).click();
        
	}
	public void enterButtonlink()
	{
		assertTrue(driver.findElement(By.id("menuUserLink")).isDisplayed());
	}
	
	
}
