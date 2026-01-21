package Testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import Pageobjectmodel.Homepage;


public class Login extends Baseclass {

    @Test(groups= {"Sanity","Master"})
    public void login()
    {
        Homepage hm = new Homepage(driver);
        hm.myaccount();
        hm.clicklogin();
        driver.findElement(By.id("input-email")).sendKeys("Fun14390@yopmail.com");
        driver.findElement(By.id("input-password")).sendKeys("Test@123");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        hm.clicklogout();
    }
}
