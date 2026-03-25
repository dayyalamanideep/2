package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Homepage;

public class Tc_24 extends Baseclass{

	@Test
	public void validateforgotpasswordlink()
	{
		Homepage hp = new Homepage(driver);
		hp.myaccount();
		hp.clicklogin();
		hp.clickforgotpassword();
	
	
	Assert.assertTrue(driver.getCurrentUrl().contains("forgotten"),"url not matched");
		
		
	}
}
