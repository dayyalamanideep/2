package Testcases;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc19  extends Baseclass{
	@Test
public void Arraylistusing()
{
List<WebElement>	dropdowns=driver.findElements(By.xpath("//a[@data-toggle='dropdown']"));

ArrayList<String> actuallist = new  ArrayList<>();

for(WebElement ele : dropdowns)
{
	actuallist.add(ele.getText().trim());
}

ArrayList<String> expectedList = new ArrayList<String>();
expectedList.add("My Account");
expectedList.add("Desktops");
expectedList.add("Laptops & Notebooks");
expectedList.add("Components");
expectedList.add("MP3 Players");

Assert.assertEquals(actuallist, expectedList);

}

}
