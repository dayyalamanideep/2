package Testcases;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc_001 extends Baseclass{

	@Test
	
	public void PDP()
	{
		driver.findElement(By.xpath("//img[@alt='iPhone']")).click();
		boolean flag = driver.findElement(By.xpath("//img[@alt='iPhone']")).isDisplayed();

		if(flag){
		    System.out.println("PASS: iPhone image is displayed");
		} else {
		    System.out.println("FAIL: iPhone image is NOT displayed");
		}
		String actualPrice = driver.findElement(By.xpath("//h2[contains(text(),'$123.20')]")).getText();
		String expectprice = "$123.20";
		Assert.assertEquals(actualPrice, expectprice,"Price mismatch!");

	boolean button=	driver.findElement(By.xpath("//button[@id='button-cart']")).isDisplayed();
	
	Assert.assertTrue(button,"Add to Cart button is NOT displayed");
	
	String actualtext =driver.findElement(By.xpath("//h1[contains(text() , 'iPhone')]")).getText();
	String expectedtext= "iPhone";
	
	Assert.assertEquals(actualtext,expectedtext,"text is invalid");
	// Get actual description text
	String actualDesc = driver.findElement(By.id("tab-description")).getText();
	
	System.err.println(actualDesc);

	// Expected description text
	String expectedDesc = "iPhone is a revolutionary new mobile phone that allows you to make a call by simply "
	        + "tapping a name or number in your address book, a favorites list, or a call log. It also automatically "
	        + "syncs all your contacts from a PC, Mac, or Internet service. And it lets you select and listen to "
	        + "voicemail messages in whatever order you want just like email.";

	// Verify using assertion
	Assert.assertEquals(actualDesc, expectedDesc, "Description text does not match!");

	
		
		
	}
}
