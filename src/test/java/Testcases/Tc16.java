package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc16 extends Baseclass {
	
@Test
	public void productsserach()
	{
	Searchpage sc = new Searchpage(driver);
	sc.search("Macbook");
	sc.search();
	 WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement ele = mywait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[contains(text(),'Search')]")
	            )
	        );
String Actualtext =ele.getText();
 Assert.assertTrue(Actualtext.contains("Search"),"text is not equal");
 
 WebElement ele2 = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(text(),'Add')])[1]")));
 ele2.click();
  //mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@id='cart-total']"))).click();
 for (int i = 0; i < 3; i++) {
	    try {
	        mywait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//span[@id='cart-total']")
	        )).click();
	        break;
	    } catch (StaleElementReferenceException e) {
	        // retry
	    }
	}

driver.findElement(By.xpath("(//i[@class='fa fa-shopping-cart'])[3]")).click();
WebElement productname = mywait.until(
	    ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("(//a[contains(text(),'MacBook')])[1]")
	    )
	);
String actual = productname.getText();
String expected = "MacBook";
Assert.assertEquals(actual.contains(expected), "product not found");
	
	}
}
