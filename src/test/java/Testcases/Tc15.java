package Testcases;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc15 extends Baseclass{
	
	@Test
	public void Arrayexample()
	{
		String[] expectedproducts = {"MacBook", "iPhone", "Apple Cinema 30", "Canon EOS 5D"};
		
	List<WebElement> totalproducts=	 driver.findElements(By.xpath("//div[@class='caption']//a"));
	
	List<String> actualproducts = new ArrayList<>();
	
	for(WebElement allproducts :totalproducts)
	{
		actualproducts.add(allproducts.getText().trim());
	}
		
		for(String expected : expectedproducts)
		{
			Assert.assertTrue(actualproducts.contains(expected),expected+"is not presnt");
		}
	}
	
	

}
