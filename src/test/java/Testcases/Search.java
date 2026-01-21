package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pageobjectmodel.Searchpage;

public class Search {
 public WebDriver driver;
 


	@BeforeClass
	void setup()
	{
		driver=  new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@AfterClass
	void Teardown()
	{
		
	}
	
	@Test
	
	void search_product()
	{
		Searchpage sc= new Searchpage(driver);
		sc.search("mac");
		sc.clicksearch();
		driver.findElement(By.xpath("//div[@class='image']//img[@title='iMac']")).click();
		driver.findElement(By.id("button-cart")).click();
		WebElement successMsg = driver.findElement(By.xpath("//div[contains(@class,'alert-success')]"));
		boolean isDisplayed = successMsg.isDisplayed();
		System.out.println("mani"+isDisplayed);
		Assert.assertTrue(isDisplayed,"Success message not displayed!");
		
		
		
		
	}


}