package Pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Basepage{

	public Homepage(WebDriver driver)
	{
		super(driver);
	}
	
	
	@FindBy(xpath="//span[@class='caret']")
	WebElement lnkmyaccount;
	
	@FindBy(xpath="//a[text()='Register']")
	WebElement lnkRegistration;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[text()='Login']")
	WebElement lnklogin;
	
	@FindBy(xpath="//div[@class='list-group']//a[text()='Logout']")
	WebElement lnklogout;
	
	@FindBy(xpath ="(//a[text()='Forgotten Password'])[1]")
	WebElement lnkforgotpassword;
public void myaccount()
{
	lnkmyaccount.click();
}

public void clickregistration()
{
	lnkRegistration.click();
}
	
public void clicklogin()
{
	lnklogin.click();
}

public void clicklogout()
{
	lnklogout.click();
}

public void clickforgotpassword()
{
	lnkforgotpassword.click();
}
}
