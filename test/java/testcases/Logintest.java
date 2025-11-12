package testcases;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.TestBase;
import page.Cartpage;
import page.Homepage;
import page.Loginpage;

public class Logintest extends TestBase{
	
	Loginpage obj;
	Homepage hpg;
	Cartpage cpg;
	
	@BeforeClass
	public void objinit()
	{
		obj=new Loginpage(driver);
		hpg=new Homepage(driver);
		cpg=new Cartpage(driver);
	}
	
	@Test
	public void tc001() throws IOException, InterruptedException
	{
		obj.navigateLogin();
		obj.setUsername("Samitha");
		obj.setPassword("Sam@123");
		obj.setLogin();
		WebElement lg=obj.successLogin();
		Assert.assertTrue(lg.isDisplayed());
		
	}
	
	@Test
	public void tc002() throws InterruptedException
	{
		hpg.selectProduct();
		hpg.validateName();
		hpg.validatePrice();
		hpg.valDescription();
		hpg.addToCart();
	}
	
	@Test
	public void tc003() throws InterruptedException
	{
		cpg.navigateCart();
		WebElement product=cpg.cartProduct();
		Assert.assertTrue(product.isDisplayed());
		WebElement price=cpg.cartPrice();
		Assert.assertTrue(price.isDisplayed());
		cpg.checkOut();
		WebElement confirm=cpg.confirmOrder();
		Assert.assertTrue(confirm.isDisplayed());
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}

}
