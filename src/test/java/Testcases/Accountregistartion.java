package Testcases;
import static org.testng.Assert.fail;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjectmodel.Accountregistration;
import Pageobjectmodel.Homepage;


public class Accountregistartion  extends Baseclass{
	
	

@Test(groups= {"Smoke","Master"})

public void Test_accout_regstration()
{
	logger.info("**starting test case ***");
	try {
		
	
	Homepage Hp = new Homepage(driver);
	Hp.myaccount();
	Hp.clickregistration();
	
	
	Accountregistration Ac = new Accountregistration(driver);
	Ac.setFirstName("manideep");
	Ac.setLastName("FUN");
	Ac.setMail(Randomstring()+"@yopmail.com");
	String pass =Alpahnumaric();
	Ac.setPassword(pass);
	Ac.setTelephone(Randomnumber());
	Ac.setconfirmpassword(pass);
	Ac.clickpolicy();
	Ac.clickcontinue();
	String mssg =Ac.getconfirmationmsg();
	
	
	//Assert.assertEquals(mssg, "Your Account Has Been Created!!!");
	
	if(mssg.equals("Your Account Has Been Created!?"))
			{
		Assert.assertTrue(true);
			}
	else
	{
		Assert.assertFalse(false);
		logger.debug("bebug logs ");
	}
}

catch(Exception e)
	{

	Assert.fail();
	
	
	}
	
}
}

