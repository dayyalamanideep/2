package Pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Accountlogin extends Basepage {
	
	public Accountlogin(WebDriver driver)
	{
		super(driver);
	}
	
@FindBy(id = "input-email")
 private WebElement email;

@FindBy(id ="input-password")
 private WebElement password ;

@FindBy(xpath ="//input[@value = 'Login']")
WebElement btnlogin;

public void Email(String textmail)
{
	email.sendKeys(textmail);
}

public void Password(String textpassword)
{
	password.sendKeys(textpassword);
}

public void logn()
{
	btnlogin.click();
}

}
