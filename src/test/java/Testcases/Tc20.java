package Testcases;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Destops;

public class Tc20 extends Baseclass {

	
@Test
	public void sortingproducts()
	{
		Destops dp = new Destops(driver);
		dp.clikdestops();
		dp.clickalldestops();
	WebElement drop=	driver.findElement(By.id("input-sort"));
	Select sc = new Select(drop);
	sc.selectByIndex(3);
	
List<WebElement>	totalprics=driver.findElements(By.xpath("//p[@class='price']"));

List<String> actualprice= new ArrayList<String>();

for(WebElement e : totalprics )
{
	String prince= e.getText().split("\n")[0].split(" ")[0];
	actualprice.add(prince);
}

ArrayList<String> expected = new ArrayList<>();

expected.add("$98.00");
expected.add("$110.00");
expected.add("$122.00");
expected.add("$122.00");
expected.add("$122.00");
expected.add("$122.00");
expected.add("$123.20");
expected.add("$242.00");
expected.add("$337.99");
expected.add("$602.00");
expected.add("$1,202.00");
expected.add("$1,202.00");

Assert.assertEquals(actualprice,expected );
	}
	}


