package Testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Tc_004  extends Baseclass{

	@Test
	
	public void  Addtowishlist()
	{
		Searchpage sc = new Searchpage(driver);
		sc.search("mac");
		sc.clicksearch();
		driver.findElement(By.xpath("//img[@alt='iMac' ]")).click();
	 String Actualtext =	driver.findElement(By.xpath("//div[@id='content' ]//h1")).getText();
	String   Expectedtext ="iMac";
	Assert.assertEquals(Actualtext, Expectedtext,"text is wrong");
	
	driver.findElement(By.xpath("(//button[@data-original-title='Add to Wish List'])[1]")).click();
String suctext =driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText();
System.out.println(suctext);

Assert.assertTrue(suctext.contains("You must login or create an account to save iMac to your wish list!"),"text not displayed");
	}
}
