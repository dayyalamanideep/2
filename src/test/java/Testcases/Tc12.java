package Testcases;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Accountlogin;
import Pageobjectmodel.Homepage;
import Pageobjectmodel.Searchpage;
import Pageobjectmodel.Wishlist;

public class Tc12 extends Baseclass {

		@Test
		
 public void verifyproductdetailsusinghaspmap()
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
			sc.search();
			
			
			Wishlist wl = new Wishlist(driver);
			wl.clckwishlis();
			wl.wishlistclick();
			
			/*HashMap<String ,String> Expecteddata= new HashMap<>();
			Expecteddata.put("Productname", "iPhone");
			//Expecteddata.put("price", "123.20");
			//Expecteddata.put("stock", "Out Of Stock");
			
			WebElement productname	=driver.findElement(By.xpath("//a[text()='iPhone']"));
			
			HashMap<String,String > Actualdata = new HashMap<>();
			Actualdata.put("Productname",productname.getText() );
			
			Assert.assertEquals(Expecteddata, Actualdata, "values are not matched ");*/
			
			
			HashMap<String ,String> Expecteddata = new HashMap<>();
			Expecteddata.put("Productname", "iPhone");
			
			WebElement productname	=driver.findElement(By.xpath("//a[text()='iPhone']"));
			
			HashMap<String,String> Actualdata = new HashMap<>();
			Actualdata.put("Productname", productname.getText());
			
			Assert.assertEquals(Expecteddata,Actualdata, "values are not matched");
			
			
			
	
 }
	}


