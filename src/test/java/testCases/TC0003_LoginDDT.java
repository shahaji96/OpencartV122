package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccount;
import testBase.TestBaseClass;
import utilities.DataProviders;

public class TC0003_LoginDDT extends TestBaseClass {
	
	@Test(dataProvider="LoginData",dataProviderClass= DataProviders.class,groups="DataDriven")//getting data provider from different class
	public void verify_LoginDDT(String email, String pswd, String expres) throws InterruptedException
	{
		logger.info("***Starting- TC0003_LoginDDT******* ");
		
		try
		{
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
				
		//Loginpage
		LoginPage lp = new LoginPage(driver);
		lp.setEmailId(email);
		lp.setPassword(pswd);
		lp.clickLoginBtn();
				
		//AccountPage
		MyAccount mp= new MyAccount(driver);
		boolean targetPage=mp.isMyPageAccountExist();
		
		/*
		 *Data is valid - login success - test pass - logout
		 *login failed - test fail
		 *
		 *Data is invalid - login success - test fail - logout
		 *login failed - test pass
		 */

		if(expres.equalsIgnoreCase("Valid")) 
		{
		    if(targetPage==true) 
		    {
		        mp.clickLogout();
		        Assert.assertTrue(true);
		    } 
		    else 
		    {
		        Assert.assertTrue(false);
		    }
		}

		if(expres.equalsIgnoreCase("Invalid"))
		{
		    if(targetPage==true)
		    {
		        mp.clickLogout();
		        Assert.assertTrue(false);
		    }
		    
		    else
		    {
		    	Assert.assertTrue(true);
		    }
		}
		}catch(Exception e) 
		{
			Assert.fail();
		}
		
		Thread.sleep(3000);
		logger.info("***Finnished- TC0003_LoginDDT******* ");
		
	}

}
