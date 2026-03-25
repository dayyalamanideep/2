package Testcases;

import java.util.LinkedList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Tc18 extends Baseclass {

	
	@Test
	public void Linkedlist()
	{
		LinkedList<String> productnames = new LinkedList<>();
		 
		
WebElement product	driver.findElement(By.xpath("(//span[text()='Add to Cart'])[1]"));
productnames.add(product.getText());
	
	}
}
