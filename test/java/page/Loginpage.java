package page;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utility.ExcelUtility;

public class Loginpage extends ExcelUtility{
	
	WebDriver driver;
	public Loginpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void navigateLogin()
	{
		WebElement lgin=driver.findElement(By.linkText("Log in"));
		lgin.click();
	}
	
	public void setUsername(String usr) 
	{
		WebElement user=driver.findElement(By.id("loginusername"));
		user.sendKeys(usr);
	}
	public void setPassword(String pass) throws InterruptedException
	{
		WebElement passw=driver.findElement(By.id("loginpassword"));
		passw.sendKeys(pass);
		Thread.sleep(1000);
	}
	public void setLogin()
	{
		WebElement login=driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login.click();
	}
	public WebElement successLogin()
	{
		WebElement lgout=driver.findElement(By.linkText("Log out"));
		return lgout;
	}
}
