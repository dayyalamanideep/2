package Pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Wishlist extends Basepage {
	
	public Wishlist(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath ="//button[@data-original-title='Add to Wish List']")
	WebElement clckwishlistbutton;//to click on wish list button
	
	@FindBy(xpath="//a[@id='wishlist-total']//span[@class='hidden-xs hidden-sm hidden-md']")
	WebElement wishlist;//to reachout to wishlist page
		public void clckwishlis()
		{
			clckwishlistbutton.click();
		}
	public void wishlistclick()
	{
		wishlist.click();
	}
}
