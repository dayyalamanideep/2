package Testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;


import Testbase.Baseclass;

public class Tc_25 extends Baseclass
{
	
	
	       @Test
	   	public void validateforgotpasswordlink()
	   	{
	        // Click Search Button
	        driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg")).click();

	        // Verify Product Displayed
	        String productName = driver.findElement(By.linkText("MacBook")).getText();

	        if(productName.equals("MacBook")) {
	            System.out.println("Test Passed - MacBook is displayed");
	        } else {
	            System.out.println("Test Failed");
	        }

}
	    }


