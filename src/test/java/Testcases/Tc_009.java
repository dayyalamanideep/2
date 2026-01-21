package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc_009 extends Baseclass{
	
	@Test
	
	public void CartPersistenceAfterBrowserRefresh()
	{
		
		Searchpage sc =new Searchpage(driver);
		sc.search("mac");
		sc.clicksearch();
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
		WebElement  shoppingcartvalidation = driver.findElement(By.xpath("//a[text()='Shopping Cart']"));
		Assert.assertTrue(shoppingcartvalidation.getText().contains("Shopping Cart"));
		WebElement quentity =driver.findElement(By.xpath("//input[@type='text'  and @size='1']"));
		String qty= quentity.getAttribute("value");
		Assert.assertEquals( qty,"1", "size is not matched");
		driver.navigate().refresh();
		WebElement quentity2 =driver.findElement(By.xpath("//input[@type='text'  and @size='1']"));
		String qty2= quentity2.getAttribute("value");
		Assert.assertEquals( qty2,"1", "size is not matched");
		driver.findElement(By.xpath("//button[@type='button' and @data-loading-text='Loading...']")).click();
		WebElement headerquantity = driver.findElement(By.xpath("//td[@class='text-right']"));
		System.out.println(headerquantity.getText());
		Assert.assertTrue(headerquantity.getText().contains("1")," 1");
		WebElement headproductname =driver.findElement(By.xpath("(//a[text()='iMac'])[1]"));
		Assert.assertTrue(headproductname.getText().contains("iMac"), "iMac");
	}

}
