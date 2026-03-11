package Testcases;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc21 extends Baseclass {
	
	@Test
	public void  Linkedlistusing()
	{
		Searchpage sc = new Searchpage(driver);
		sc.search("mac");
		sc.search();
		
List<WebElement> allproducts =driver.findElements(By.xpath("//div[@class='caption']/h4/a"));


Queue<String> storeproducts = new LinkedList<String>();

for(WebElement p : allproducts)
{
	storeproducts.add(p.getText());
	System.out.println(p);
}

while(!storeproducts.isEmpty())
{
	String productname = storeproducts.poll();
	 System.out.println("Verifying product: " + productname);

//Click on product link
driver.findElement(By.linkText(productname)).click();

// Verify product page opened (print title)
System.out.println("Product page title: " + driver.getTitle());

// Go back to search results page
driver.navigate().back();
}

	}

}
