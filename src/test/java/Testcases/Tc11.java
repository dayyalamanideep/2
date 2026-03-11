package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Accountlogin;
import Pageobjectmodel.Homepage;
import Pageobjectmodel.Searchpage;
import Pageobjectmodel.Wishlist;

public class Tc11 extends Baseclass {

	@Test
	public void verifyproductinwishlist()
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
		wl.wishlistclick();
		
	WebElement productname	=driver.findElement(By.xpath("//a[text()='iPhone']"));
	Assert.assertEquals(productname.getText(), "iPhone");
	/*WebElement price = driver.findElement(By.xpath("//div[@class='price']"));
System.out.println(price.getText());
	Assert.assertTrue(price.getText().contains("$123.20"),"price is differnt" );*/
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement price = wait.until(
	    ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[@class='price']")
	    )
	);

	Assert.assertTrue(price.getText().contains("$123.20"),
	        "Price is different");
	
	
	WebElement  productstock = driver.findElement(By.xpath("//td[@class='text-right' and text()='Out Of Stock']"));
System.out.println(	productstock.getText());
Assert.assertTrue(productstock.getText().contains("Out Of Stock"), "Out Of Stock");
	
}}
