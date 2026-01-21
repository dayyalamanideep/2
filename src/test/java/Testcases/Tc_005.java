package Testcases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Tc_005  extends Baseclass{
	@Test
	public void productcomparison()
	{
		 Searchpage sc = new Searchpage(driver);
		 sc.search("mac");
		 sc.clicksearch();
		 
	List<WebElement> comparebut=	 driver.findElements(By.xpath("//button[@data-original-title='Compare this Product']"));
	Assert.assertEquals(comparebut.size() ,4);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	JavascriptExecutor js = (JavascriptExecutor)driver;
	WebElement compareBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@data-original-title='Compare this Product'])[1]")));
	js.executeScript("arguments[0].scrollIntoView(false);", compareBtn);
	compareBtn.click();
WebElement text= driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"));
System.out.println(text.getText());
Assert.assertTrue(text.getText().contains("You have added iMac to your product comparison"),"text not matched");
	WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement compare2Btn = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@data-original-title='Compare this Product'])[2]")));
	js.executeScript("arguments[0].scrollIntoView(false);", compare2Btn);
	js.executeScript("arguments[0].click()",  compare2Btn);
	WebElement text2= driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"));
	System.out.println(text2.getText());
	Assert.assertTrue(text2.getText().contains("You have added iMac to your product comparison"),"text not matched");
	
try
{
	driver.findElement(By.xpath("//a[text()='product comparison']")).click();
	}
catch(StaleElementReferenceException e)
{
	System.out.println("we have exception");
	WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement newElement = wait4.until(
        ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='product comparison']"))
    );
    newElement.click();
	 WebElement  contentpagevalidation =   driver.findElement(By.xpath("//div[@id='content']//h1"));
	 
	 System.out.println(contentpagevalidation.getText());
	 Assert.assertTrue(contentpagevalidation.getText().contains("Product Comparison"), "contentpageisnotopend");
	List<WebElement> totalproducts=driver.findElements(By.xpath("//img[@class='img-thumbnail']"));
	Assert.assertEquals(totalproducts.size(), 2, "total products are not correct");
}
}

}