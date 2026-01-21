package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc_008 extends Baseclass {
	
	@Test
	
	public void EstimateShippingandTaxes()
	{
		Searchpage sc =new Searchpage(driver);
		sc.search("mac");
		sc.clicksearch();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		driver.findElement(By.xpath("(//img[@class='img-responsive'])[1]")).click();
		WebElement producttitle =driver.findElement(By.xpath("//h1[text()='iMac']"));
		Assert.assertTrue(producttitle.getText().contains("iMac"), "Product title is not valid");
		
		WebElement addtocartbtn=	driver.findElement(By.id("button-cart"));
		Assert.assertTrue(addtocartbtn.isDisplayed(), "addtoacrtbutton is not displayed");
		Assert.assertTrue(addtocartbtn.isEnabled(), "addtocartbutton is not eanabled");
		addtocartbtn.click();
		WebElement sucessmsgvalidation =driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"));
		System.out.println(sucessmsgvalidation.getText());
		Assert.assertTrue(sucessmsgvalidation.getText().contains("You have added iMac to your shopping cart!"),"product is not added suceffully");
		driver.findElement(By.xpath("//a[text()='shopping cart']")).click();
	WebElement clk=	driver.findElement(By.xpath("//a[text()='Estimate Shipping & Taxes ']"));
	clk.click();
		js.executeScript("arguments[0].scrollIntoView();", clk);
		
	WebElement selcounty=	driver.findElement(By.xpath("//select[@name='country_id']"));
	Select drp = new Select(selcounty);
	drp.selectByVisibleText("India");
	
WebElement selstate =	driver.findElement(By.xpath("//select[@name='zone_id']"));
Select drpstate = new Select(selstate);
drpstate.selectByVisibleText("Telangana");

driver.findElement(By.xpath("//input[@name='postcode']")).sendKeys("505001");
driver.findElement(By.xpath("//button[@id='button-quote']")).click();
WebElement text =driver.findElement(By.xpath("//input[@type='radio']/parent::label"));
System.out.println(text.getText());
Assert.assertTrue(text.getText().contains("Flat Shipping Rate - $8.00"),"Flat Shipping Rate - $8.00");
driver.findElement(By.xpath("//input[@type='radio']")).click();
driver.findElement(By.xpath("//input[@value='Apply Shipping']")).click();
WebElement textcomp=driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"));
System.out.println(textcomp.getText());
Assert.assertTrue(textcomp.getText().contains("Your shipping estimate has been applied!"),"Your shipping estimate has been applied!");
WebElement shippingvalidation=driver.findElement(By.xpath("//strong[text()=\"Flat Shipping Rate:\"]"));
Assert.assertTrue(shippingvalidation.getText().contains("Flat Shipping Rate:"), "Flat Shipping Rate:");



		
	}

}
