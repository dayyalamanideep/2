package Testcases;

import static org.testng.Assert.assertTrue;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc_002  extends Baseclass{
	
	@Test
	public void search()
	{
		Searchpage sc = new Searchpage(driver);
		sc.search("mac");
		sc.clicksearch();
		
		//For list of products
		
	List<WebElement> lstmacs=	driver.findElements(By.xpath("//img[contains(@alt,'Mac')]"));
int actualsize=	lstmacs.size();
	int expectedsize = 4;
	Assert.assertEquals(actualsize,expectedsize, "list of products are incoreect");
	
	
	// for price verfication
	
	List<WebElement> prices=driver.findElements(By.xpath("//div[@class='caption']//p[@class='price']"));
	
	Assert.assertEquals(prices.size(),4,"Price count mismatch!");
	
	for(WebElement price : prices)
	{
		String pricetext = price.getText().trim();
		
		Assert.assertFalse(pricetext.isEmpty(), "Price text is empty!");
		Assert.assertTrue(pricetext.contains("$"), "Price does NOT contain currency symbol!");
	}
	
	//for addtocartbutton verification
	
	List<WebElement> Addtocart = driver.findElements(By.xpath("//button[@type='button' and contains(@onclick, 'cart.add')]"));
	
	Assert.assertEquals(Addtocart.size(), 4);
	
	for(WebElement Addtocartbuttondsply : Addtocart)
	{
		Assert.assertTrue(Addtocartbuttondsply.isDisplayed(),"button is not displayed");
		Assert.assertTrue(Addtocartbuttondsply.isEnabled(), "Btoon is not enabled");
		
		
	}
	
	//for wishlistbutton verification
	
	List<WebElement>whishlist =driver.findElements(By.xpath("//button[@data-original-title='Add to Wish List']"));
	
	Assert.assertEquals(whishlist.size(), 4);
	
	//to check it is displayed and clickable
	
	for(WebElement whish : whishlist)
	{
		Assert.assertTrue(whish.isDisplayed(),"Wishelemnt is not displayed");
		Assert.assertTrue(whish.isEnabled(), "Wishlist is not enabled");
	}
	
	//to check the discrpition visible
	
	List<WebElement>  discp= driver.findElements(By.xpath("//div[@class='caption']//p[not(@class='price')]"));
	Assert.assertEquals(discp.size(), 4, "Description count mismatch!");

	for(WebElement dis :discp)
	{
		Assert.assertTrue(dis.isDisplayed(), "Discrption is not displayed");
	}
	
	//product name varification
	
	List<WebElement> productname = driver.findElements(By.xpath("//div[@class='caption']//a"));
	
	Assert.assertEquals(productname.size(), 4);
	
	
	for(WebElement  products :productname)
	{
		Assert.assertTrue(products.isDisplayed());
	}
	
	
	
	
	}
	
	

	
}
