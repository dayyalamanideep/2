package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Accountlogin;
import Pageobjectmodel.Homepage;

public class Tc_23 extends Baseclass{
	
	@Test
public void loginwithinvalid()
{
		Homepage hp = new Homepage(driver);
		hp.myaccount();
		hp.clicklogin();
		
		Accountlogin ac =new  Accountlogin(driver);
		ac.Email("Manideep");
		ac.Password("Test@123");
		ac.logn();
	WebElement errormsg =	driver.findElement(By.xpath("//div[@class ='alert alert-danger alert-dismissible']"));
	
String Actualresult =	errormsg.getText();
	Assert.assertTrue(Actualresult.contains("Warning: No match for E-Mail Address and/or Password"),"incorrect mesage");
		
}
}
