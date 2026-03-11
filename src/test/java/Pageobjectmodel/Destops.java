package Pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Destops extends Basepage {

 public Destops (WebDriver driver)
{
	super(driver);
}


@FindBy(xpath ="//a[text()='Desktops']")
WebElement lnkdestops;

@FindBy(xpath="//a[text()='Mac (1)']")
WebElement lnlmac;

@FindBy(xpath = "//a[text() ='Show AllDesktops']")
WebElement lnkalldestops;


public void clikdestops()
{
	lnkdestops.click();
}

public void clickmac()
{
	lnlmac.click();
}

public void clickalldestops()
{
	lnkalldestops.click();
}


	}


