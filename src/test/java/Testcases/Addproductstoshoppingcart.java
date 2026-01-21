package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pageobjectmodel.Destops;

public class Addproductstoshoppingcart {

	WebDriver driver;
	@BeforeClass
	public void setup()
	{
		driver=  new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@AfterClass
	
	public void  Teardown()
	{
		
	}
	
	@Test
	
	public void Add_products()
	{
		Destops ds = new Destops(driver);
		ds.clikdestops();
		ds.clickmac();
		driver.findElement(By.xpath("//span[text()='Add to Cart']")).click();
		String confrmmsg=driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText();
		Assert.assertTrue(confrmmsg.contains("Success: You have added iMac to your shopping cart!"));
		driver.findElement(By.xpath("//a[text() ='shopping cart']")).click();
		


		
	}

}
