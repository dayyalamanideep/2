package Testcases;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc_003 extends Baseclass{
	
	@Test()
	
	public void Addtocart()
	{
	Searchpage sc= new Searchpage(driver);
	sc.search("iphone");
	sc.clicksearch();
	 driver.findElement(By.xpath("//img[@title='iPhone']")).click();
	
	
	WebElement text =driver.findElement(By.xpath("//div[@class='col-sm-4']//h1[text()='iPhone']"));
	Assert.assertTrue(text.isDisplayed(),"Text is not displayed");
	WebElement button =driver.findElement(By.xpath("//button[@id='button-cart']"));
	Assert.assertTrue(button.isDisplayed());
	Assert.assertTrue(button.isEnabled());
	button.click();
WebElement succesmsg =	driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"));

String Actualresult= succesmsg.getText().replace("\n", " ").trim();
Assert.assertTrue(Actualresult.contains("Success: You have added iPhone to your shopping cart!"),
        "Success message is incorrect");
	
//vertfing product quantity in tha cart

driver.findElement(By.xpath("//button[@data-toggle='dropdown' and @type='button']")).click();

	

}
}
