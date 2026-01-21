package Testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Pageobjectmodel.Destops;
import Pageobjectmodel.Wishlist;

public class Productisaddedsucessfullytowishlist extends Baseclass {
	
	@Test()
	
	public void wishlist()
	{
		Destops dp = new Destops(driver);
				{
			dp.clikdestops();
			dp.clickmac();
			
			driver.findElement(By.xpath("//button[@data-original-title='Add to Wish List']")).click();
				}
		/*Wishlist  ws= new Wishlist(driver);
		{
			driver.findElement()
		}*/
		
	
	
}}