package Testcases;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc_22 extends Baseclass {
	
	
	@Test

	public void search()
	{
		Searchpage sc = new Searchpage(driver);
		sc.search("mac");
		sc.search();
		
		driver.findElement(By.xpath("//img[@alt='iMac']")).click();
		
		HashMap<String,String> Expected = new HashMap<String,String>();
		Expected.put("name", "iMac");
		
		WebElement productname = driver.findElement(By.xpath("//h1[text()='iMac']"));
		HashMap<String,String> Actual = new HashMap<String,String>();
		Actual.put("name", productname.getText());
		
		Assert.assertEquals(Expected, Actual);
		
	}
	


	
}
