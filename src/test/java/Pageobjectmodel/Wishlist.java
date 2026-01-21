package Pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Wishlist extends Basepage {
	
	public Wishlist(WebDriver driver)
	{
		super(driver);
	}
	
	
	@FindBy(xpath="//a[@id='wishlist-total']//span[@class='hidden-xs hidden-sm hidden-md']")
	WebElement wishlist;

	public void wishlistclick()
	{
		wishlist.click();
	}
}
