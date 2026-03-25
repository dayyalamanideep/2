package Testcases;

import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Accountlogin;
import Pageobjectmodel.Homepage;
import Pageobjectmodel.Wishlist;

public class Tc13 extends Baseclass {


		@Test
public void verifyduplicateproductsusinghasset()
{
			Homepage hm = new Homepage(driver);
			hm.myaccount();
			hm.clicklogin();
			
			Accountlogin ac = new Accountlogin(driver);
			ac.Email("fun143@yopmail.com");
			ac.Password("Test@123");
			ac.logn();
			
			Wishlist wl = new Wishlist(driver);
			wl.clckwishlis();
			wl.wishlistclick();
			
	List<WebElement> products = driver.findElements(By.xpath("//td[@class='text-left']//a[position()=2 or position()=3]"));
			
	HashSet<String> uniqueproducts = new HashSet<String>();//use for unique values
	
	for(WebElement product : products)
	{
		uniqueproducts.add(product.getText());//stored unique values here
	}
	Assert.assertEquals(products.size(), uniqueproducts.size(),"duplicates found");//comapred unique values here
}
	}


