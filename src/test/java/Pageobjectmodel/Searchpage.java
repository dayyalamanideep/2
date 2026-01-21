package Pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Searchpage extends Basepage {

	public Searchpage (WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='search']")
	WebElement searchsendtext;
	
	@FindBy(xpath= "//button[ @class='btn btn-default btn-lg']")
	WebElement clicksearchbutton;


public void search(String text)
{
	searchsendtext.sendKeys(text);
}
 
public void clicksearch()
{
	clicksearchbutton.click();
}
}
