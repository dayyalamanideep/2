package Testcases;

import org.testng.annotations.Test;

import Pageobjectmodel.Accountlogin;
import Pageobjectmodel.Searchpage;
import Pageobjectmodel.Wishlist;

public class Tc_10 extends Baseclass {

@Test

public void addproducttowishlist()

{
	Searchpage sc = new Searchpage(driver);
	sc.search("iphone");
	sc.clicksearch();
	
	
	Wishlist wl = new Wishlist(driver);
	wl.wishlistclick();
	
	Accountlogin ac = new Accountlogin(driver);
	
	ac.Email("Fun143@yopmail.com");
	ac.Password("Test@123");
	ac.logn();
	
}

}