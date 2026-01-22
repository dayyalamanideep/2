package Testcases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Accountlogin;
import Pageobjectmodel.Homepage;
import Pageobjectmodel.Searchpage;
import Pageobjectmodel.Wishlist;

public class Tc_10 extends Baseclass {

@Test

public void addproducttowishlist()

{
	Homepage hm = new Homepage(driver);
	hm.myaccount();
	hm.clicklogin();
	
	Accountlogin ac = new Accountlogin(driver);
	ac.Email("fun143@yopmail.com");
	ac.Password("Test@123");
	ac.logn();
	
	Searchpage sc = new Searchpage(driver);
	sc.search("iphone");
	sc.clicksearch();
	
	
	Wishlist wl = new Wishlist(driver);
	wl.clckwishlis();
	
WebElement sucessmsg	=driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"));
System.out.println(sucessmsg.getText());
	Assert.assertTrue(sucessmsg.getText().contains("You have added iPhone to your wish list!"),"product is not added susessfully");
	
	
}

}