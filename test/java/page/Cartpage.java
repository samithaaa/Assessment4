package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Cartpage {
	WebDriver driver;
	public Cartpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void navigateCart() throws InterruptedException
	{
		WebElement cart=driver.findElement(By.linkText("Cart"));
		cart.click();
		Thread.sleep(1000);
	}
	
	public WebElement cartProduct()
	{
		WebElement proname= driver.findElement(By.xpath("//td[text()='Sony vaio i5']"));
		return proname;
	}

	public WebElement cartPrice()
	{
		WebElement price=driver.findElement(By.xpath("//td[text()='790']"));
		return price;
	}
	public void checkOut() throws InterruptedException
	{
		WebElement order=driver.findElement(By.xpath("//button[text()='Place Order']"));
		order.click();
		WebElement name=driver.findElement(By.id("name"));
		name.sendKeys("Samitha");
		WebElement country=driver.findElement(By.id("country"));
		country.sendKeys("India");
		WebElement city=driver.findElement(By.id("city"));
		city.sendKeys("Delhi");
		Thread.sleep(1000);
		WebElement card=driver.findElement(By.id("card"));
		card.sendKeys("1234 4567 8901");
		WebElement month=driver.findElement(By.id("month"));
		month.sendKeys("December");
		WebElement year=driver.findElement(By.id("year"));
		year.sendKeys("2026");
		Thread.sleep(1000);
		WebElement purchase=driver.findElement(By.xpath("//button[text()='Purchase']"));
		purchase.click();
		
	}
	public WebElement confirmOrder() throws InterruptedException
	{
		Thread.sleep(1000);
		WebElement confirm=driver.findElement(By.xpath("//h2[text()='Thank you for your purchase!']"));
		return confirm;
	}

}
