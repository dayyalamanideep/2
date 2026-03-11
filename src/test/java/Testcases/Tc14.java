package Testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Homepage;

public class Tc14 extends  Baseclass {

	@Test
	
	public void invaildcardiatials()
	{
		Homepage hm =new Homepage(driver);
		hm.myaccount();
		hm.clicklogin();
		driver.findElement(By.name("email")).sendKeys("mammma");
		driver.findElement(By.name("password")).sendKeys("jakkka");
		driver.findElement(By.xpath("//input[@type='submit' ]")).click();
		String expected = "Warning: No match for E-Mail Address and/or Password.";
		
	String actualtext	=driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible' ]")).getText();
	
	Assert.assertEquals(actualtext, expected);
		
		
	}
}
