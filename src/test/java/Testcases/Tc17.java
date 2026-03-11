package Testcases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Accountlogin;
import Pageobjectmodel.Homepage;

public class Tc17 extends Baseclass{

	@Test
	public void exceptiontest()
	{
		try {
		Homepage hm = new Homepage(driver);
		hm.myaccount();
		hm.clicklogin();
		
		Accountlogin al = new Accountlogin(driver);
		driver.findElement(By.id("mail"));
		al.Password("Test@13");
		al.logn();
		String loginpassed = "Account";
		
	WebElement Accountpage =	driver.findElement(By.xpath("//a[text()='Account']"));
	
	String Exceptedresult =Accountpage.getText();
		
		Assert.assertEquals(Exceptedresult,loginpassed );
		}
		catch(Exception e)
		{
			// Login failed – exception handled
		    System.out.println("Login failed, error message displayed");
		System.out.println(  e.getMessage());
		    
		}
	}
}
