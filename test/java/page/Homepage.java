package page;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Homepage {
	WebDriver driver;
	
	public Homepage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public void selectProduct() throws InterruptedException
	{
		WebElement lap=driver.findElement(By.linkText("Laptops"));
		lap.click();
		Thread.sleep(1000);
		WebElement sony=driver.findElement(By.linkText("Sony vaio i5"));
		sony.click();
		
	}
	
	public WebElement validateName()
	{
		WebElement pname=driver.findElement(By.cssSelector("h2[class='name']"));
	    return pname;
	}
	
	public WebElement validatePrice()
	{
		WebElement price=driver.findElement(By.cssSelector("h3[class='price-container']"));
		return price;
	}
	
	public WebElement valDescription()
	{
		WebElement desc=driver.findElement(By.xpath("//strong[text()='Product description']"));
		return desc;
	}
	
	public void addToCart() throws InterruptedException
	{
		WebElement add=driver.findElement(By.linkText("Add to cart"));
		add.click();
		Thread.sleep(1000);
		driver.switchTo().alert().accept();
	}
	

	

}
